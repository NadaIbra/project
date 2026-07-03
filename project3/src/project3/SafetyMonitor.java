package project3;

public class SafetyMonitor extends Thread{
	
	private MotorController motor;
	
	public SafetyMonitor(MotorController motor) { //accesses the shared motor
		this.motor = motor;
	}
	public void run() {
		for(int i=0; i<1; i++) { //1 here is a temporary placeholder that controls the number of times it runs
			
			motor.accessMotor("Safety Monitor", 200);
		}
	}

}
