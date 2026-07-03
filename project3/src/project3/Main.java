package project3;

public class Main {

	public static void main(String[] args) {
		
		MotorController motor = new MotorController(); //creating the shared resource and the threads
		SafetyMonitor safety = new SafetyMonitor(motor);
		MotionPlanner planner = new MotionPlanner(motor);
		Log logger = new Log(motor);
		
		//assigning the priorities
		safety.setPriority(Thread.MAX_PRIORITY);
		planner.setPriority(Thread.NORM_PRIORITY);
		logger.setPriority(Thread.MIN_PRIORITY);
		
		safety.start();
		planner.start();
		logger.start();
		
		try {
			safety.join();
			planner.join();
			logger.join();
		} catch (InterruptedException e) {
			System.out.println("Interrupted...");
		}
		System.out.println(" Synchronization Completed ");
		
	}
	
}
