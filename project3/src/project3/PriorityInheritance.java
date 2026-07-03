package project3;

public class PriorityInheritance {

	public static void main(String[] args) {
		// opening new objects using the same structure as the main
		MotorController motor = new MotorController(); // creating the shared resource and the threads
		SafetyMonitor safety = new SafetyMonitor(motor);
		MotionPlanner planner = new MotionPlanner(motor);
		Log logger = new Log(motor);

		// assigning the priorities
		safety.setPriority(Thread.MAX_PRIORITY);
		planner.setPriority(Thread.NORM_PRIORITY);
		logger.setPriority(Thread.MIN_PRIORITY);
		
		System.out.println("Priority Inheritance");

		logger.start();
		try {
			Thread.sleep(50);
		} catch (InterruptedException e) {
			System.out.println("Interrupted..");
		}
		
		System.out.println("Safety monitor blocked by logger"); //priorities changes after this  in order to make logger run faster
		
		logger.setPriority(Thread.MAX_PRIORITY);

		safety.start(); 
		try {
			Thread.sleep(50);
		} catch (InterruptedException e) {
			System.out.println("Interrupted..");
		}

		planner.start();
		
		try {
			safety.join();
			planner.join();
			logger.join();
		} catch (InterruptedException e) {
			System.out.println("Interrupted..");
		}
		
		logger.setPriority(Thread.MIN_PRIORITY);
		System.out.println("logger priority restored");
		System.out.println("Priority Inheritance Completed");
	}

}
