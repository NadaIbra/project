package project3;

public class MotionPlanner extends Thread { //follows same structure as safety monitor

	private MotorController motor;

	public MotionPlanner(MotorController motor) { // accesses the shared motor
		this.motor = motor;
	}

	public void run() {
		for (int i = 0; i < 1; i++) { // 1 here is a temporary placeholder

			motor.accessMotor("MotionPlanner", 300);
		}
	}

}
