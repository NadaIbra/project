package project3;

public class Log extends Thread { //also follows same structure as both safety monitor and motion planner

	private MotorController motor;

	public Log(MotorController motor) { // accesses the shared motor
		this.motor = motor;
	}

	public void run() {
		for (int i = 0; i < 1; i++) { // 1 here is a temporary placeholder that controls the number of times it runs

			motor.accessMotor("Activity Logger", 400);
		}
	}

}
