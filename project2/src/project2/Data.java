package project2;

public class Data { //creates a shared data class that the threads can be updated in
	
	public int A1;
	public int A2;
	public int A3;
	
	public int B1;
	public int B2;
	public int B3;
	
	public boolean A1Done = false; //helps indicate if the calculations have been applied and if thread has been updated 
	public boolean A2Done = false; //in order for the threads that rely on the value to run after
	public boolean A3Done = false;
	
	public boolean B1Done = false;
	public boolean B2Done = false;
	public boolean B3Done = false;
}
