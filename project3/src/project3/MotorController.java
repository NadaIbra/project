package project3;

import java.time.LocalTime;

public class MotorController {
	public void accessMotor(String threadName, int workTime) { //allows only one thread to enter at once
		
		long askTime = System.currentTimeMillis();
		
		System.out.println(LocalTime.now() + threadName + " requesting the motor controller"); 
		
		synchronized (this){
			long startTime = System.currentTimeMillis();
			long waitingTime = startTime - askTime;
			
			System.out.println(startTime + "\n" + threadName + " has entered the motor controller after waiting time of " + waitingTime); //entering critical section
			
		}
		try {
			Thread.sleep(workTime);
		} catch (InterruptedException e) {
			System.out.println(" The thread has been interrupted");
		}
		
		long endTime = System.currentTimeMillis();
		
		System.out.println(LocalTime.now() + threadName + " is leaving the motor controller"); //leaving critical section
		System.out.println(" Response time was " + (endTime-askTime)); //time from the beginning up until the end
	}

}
