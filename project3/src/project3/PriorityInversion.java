package project3;

public class PriorityInversion {

	public static void main(String[] args) {

		// opening new objects using the same structure as the main
		MotorController motor = new MotorController(); // creating the shared resource and the threads
		SafetyMonitor safety = new SafetyMonitor(motor);
		MotionPlanner planner = new MotionPlanner(motor);
		Log logger = new Log(motor);
		
		System.out.println("Priority Inversion");

		// assigning the priorities
		safety.setPriority(Thread.MAX_PRIORITY);
		planner.setPriority(Thread.NORM_PRIORITY);
		logger.setPriority(Thread.MIN_PRIORITY);

		logger.start();
		try {
			Thread.sleep(50); //using sleep in order to make the functions overlap
		} catch (InterruptedException e) {
			System.out.println("Interrupted..");
		}
		
		safety.start(); // the order of start is changed in order for safety to be blocked
		try {
			Thread.sleep(50);
		} catch (InterruptedException e) {
			System.out.println("Interrupted..");
		}
		
		planner.start();
		try {
			Thread.sleep(50);
		} catch (InterruptedException e) {
			System.out.println("Interrupted..");
		}
		
		try {
			safety.join();
			planner.join();
			logger.join();
		} catch (InterruptedException e) {
			System.out.println("Interrupted...");
		}
		
		System.out.println(" Priority Inversion Completed");
	}
}
