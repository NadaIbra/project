package project1;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class DroneNavigationSystem {
	public static void main(String[] args) throws SystemReliabilityException {
		Sensor SensorA = new Sensor("A"); // testing the creation of a new sensor object
		Sensor SensorB = new Sensor("B");
		Sensor SensorC = new Sensor("C");

		int readingA = -1; // set as -1 to start with to remove non initialization error
		int readingB = -1;
		int readingC = -1;
		Integer Majority = null;

		try {
			
			int previousAltitude = -1; //
			int consecutiveFailures = 0; // for reliability as there shouldn't be more than 2 consecutive fails
			int validCounter = 0; // counting the failures for reliability

			for (int cycle = 1; cycle <= 10; cycle++) { // this makes the system continue for 10 cycles after the
														// initial amplitude is obtained
				try {
					readingA = SensorA.readSensor();

				} catch (SensorReadException e) {
					System.out.println(e.getMessage());
					try {
						FileWriter writer = new FileWriter("log.txt",true);
						writer.write(LocalDateTime.now() + "\n sensor failure " + e.getMessage() +"\n");
						writer.close();
						
					} catch (IOException e1) {
						System.out.println("\n Logging error has occured");
					}
					
				}

				// testing B
				try {
					readingB = SensorB.readSensor();

				} catch (SensorReadException e) {
					System.out.println(e.getMessage());
					try {
						FileWriter writer = new FileWriter("log.txt",true);
						writer.write(LocalDateTime.now() + "\n sensor failure " + e.getMessage() +"\n");
						writer.close();
						
					} catch (IOException e1) {
						System.out.println("\n Logging error has occured");
					}
					
				}
				// testing C
				try {
					readingC = SensorC.readSensor();

				} catch (SensorReadException e) {
					System.out.println(e.getMessage());
					try {
						FileWriter writer = new FileWriter("log.txt",true);
						writer.write(LocalDateTime.now() + "\n sensor failure " + e.getMessage() +"\n");
						writer.close();
						
					} catch (IOException e1) {
						System.out.println("\n Logging error has occured");
					}
					
				}

				System.out.println("Cycle " + cycle);
				System.out.println("A=" + readingA);
				System.out.println("B=" + readingB);
				System.out.println("C=" + readingC);

				if (ValidReading(readingA)) {
					validCounter++;
				}
				if (ValidReading(readingB)) {
					validCounter++;
				}
				if (ValidReading(readingC)) {
					validCounter++;
				}

				Majority = findMajority(readingA, readingB, readingC);
				
				// adding logging for the corrupted readings 
				
				if(readingA != -1 && !ValidReading(readingA)) {
					System.out.println("Sensor A reading corrupted \n");
					FileWriter writer;
					try {
						writer = new FileWriter("log.txt", true);
						writer.write(LocalDateTime.now() + "corrupted reading " + readingA+"\n");
						writer.close();
					} catch (IOException e) {
						System.out.println("\n Logging error has occured");
					}
				}
				
				if(readingB != -1 && !ValidReading(readingA)) {
					System.out.println("Sensor B reading corrupted \n");
					FileWriter writer;
					try {
						writer = new FileWriter("log.txt", true);
						writer.write(LocalDateTime.now() + "corrupted reading " + readingB +"\n");
						writer.close();
					} catch (IOException e) {
						System.out.println("\n Logging error has occured");
					}
				}
				
				if(readingC != -1 && !ValidReading(readingA)) {
					System.out.println("Sensor C reading corrupted \n");
					FileWriter writer;
					try {
						writer = new FileWriter("log.txt", true);
						writer.write(LocalDateTime.now() + "corrupted reading " + readingC +"\n");
						writer.close();
					} catch (IOException e) {
						System.out.println("\n Logging error has occured");
					}
				}

				if (Majority != null && validCounter>=2) {
					
					//outlier detection logging
					
					if(ValidReading(readingA) && readingA != Majority) {
						System.out.println("\n Reading A outlier \n");
						FileWriter writer;
						try {
							writer = new FileWriter("log.txt", true);
							writer.write(LocalDateTime.now() + "Outlier detected: " + readingA +"\n");
							writer.close();
						} catch (IOException e) {
							System.out.println("\n Logging error has occured");
						}
					}
					
					if(ValidReading(readingB) && readingB != Majority) {
						System.out.println("\n Reading B outlier \n");
						FileWriter writer;
						try {
							writer = new FileWriter("log.txt", true);
							writer.write(LocalDateTime.now() + "Outlier detected: " + readingB +"\n");
							writer.close();
						} catch (IOException e) {
							System.out.println("\n Logging error has occured");
						}
					}
					
					if(ValidReading(readingC) && readingC != Majority) {
						System.out.println("\n Reading C outlier \n");
						FileWriter writer;
						try {
							writer = new FileWriter("log.txt", true);
							writer.write(LocalDateTime.now() + "Outlier detected: " + readingC +"\n");
							writer.close();
						} catch (IOException e) {
							System.out.println("\n Logging error has occured");
						}
					}
					
					previousAltitude = Majority; // fallback as per the requirements
					System.out.println("Updated Altitude  = " + Majority);
					consecutiveFailures = 0;
						try {
							FileWriter writer = new FileWriter("log.txt",true);
							writer.write(LocalDateTime.now() + " Majority Decision Altitude: " + Majority +"\n");
							writer.close();
							
						} catch (IOException e1) {
							System.out.println("\n Logging error has occured");
						}
						
					
				} else {
					System.out.println("Fallback Altitude = " + previousAltitude);
					try {
						FileWriter writer = new FileWriter("log.txt",true);
						writer.write(LocalDateTime.now() + " Fallback Altitude: " + previousAltitude +"\n" );
						writer.close();
						
					} catch (IOException e1) {
						System.out.println("\n Logging error has occured");
					}

					consecutiveFailures++;
					System.out.println(" Number of Consecutive Failures: " + consecutiveFailures);
				}

				if (consecutiveFailures == 2) {
					throw new SystemReliabilityException("SAFE MODE: two consecutive reliability failures");

				}
			}
		} catch (SystemReliabilityException e) {
			System.out.println("SAFE MODE");
			System.out.println(e.getMessage());
			try {
				FileWriter writer = new FileWriter("log.txt",true);
				writer.write(LocalDateTime.now() + "Safe Mode Activated \n" );
				writer.close();
				
			} catch (IOException e1) {
				System.out.println("\n Logging error has occured");
			}
		}
	}

	public static boolean ValidReading(int reading) { // this checks if the readings are valid
		return reading >= 0 && reading <= 200; // set up as a method to be used in majority voting without repeating
												// code
	}

	public static Integer findMajority(int readingA, int readingB, int readingC) { // this is the majority voting setup
		if (ValidReading(readingA) && ValidReading(readingB) && readingA == readingB) { // checks if 2 out of the 3
																						// readings are valid & equal
			return readingA;
		}
		if (ValidReading(readingA) && ValidReading(readingC) && readingA == readingC) {
			return readingA;
		}
		if (ValidReading(readingC) && ValidReading(readingB) && readingC == readingB) {
			return readingC;
		}
		return null;
	}

}
