package project2;

public class Mainn {

	public static void main(String[] args) {
		
		Data data = new Data(); //running the threads and the shared data 
		ThreadA threadA = new ThreadA(data);
		ThreadB threadB = new ThreadB(data);
		
		threadA.start();
		threadB.start();
		
		try {
			threadA.join();
			threadB.join();
		} catch (InterruptedException e) {
			System.out.println("Interrupted"); //in case any exceptions take place
			e.printStackTrace();
		}
		
		System.out.println("\n Final Results: ");
		System.out.println("\n A1 = " + data.A1 + "\n A2 =" + data.A2 + "\n A3 = " + data.A3);
		System.out.println("\n B1 = " + data.B1 + "\n B2 =" + data.B2 + "\n B3 = " + data.B3); //prints out the results

	}

}
