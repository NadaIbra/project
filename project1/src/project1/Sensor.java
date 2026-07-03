package project1;

import java.util.Random;

public class Sensor {
	private String SensorID;
	private Random random;
	
	public Sensor(String SensorID) { //to be able to create 3 seperate sensor objects 
		this.SensorID = SensorID;
		this.random = new Random();
	}
	public int readSensor() throws SensorReadException {
		int chance =  random.nextInt(100);
		int reading = random.nextInt(201); //using 200 goes up to 199 hence chose 201
		
		if(chance<15) {
			throw new SensorReadException("Failed to read sensor "+ SensorID); // to execute the required exception
		}
		else if(chance< 30) {
			return 201 + random.nextInt(200); 
		}
		return reading; //returns a number within the required range
	}

}
