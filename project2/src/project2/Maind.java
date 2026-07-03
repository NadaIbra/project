package project2;

public class Maind {

	public static void main(String[] args) {
		
		int tests= 100; //following part d specifications setting the number of iterations to be 100
		int correct = 0;
		
		for(int i=0; i<tests; i++ ) {
			
				Data data = new Data();
				ThreadA threadA = new ThreadA(data);
				ThreadB threadB = new ThreadB(data);
				
				threadA.start();
				threadB.start();
				
				try {
					threadA.join();
					threadB.join();
				} catch (InterruptedException e) {
					System.out.println("Interrupted");
					e.printStackTrace();
				}
				
				//unnecessary to print results 100 times, so instead comparing them to the correct previous output and use a correctness count
				
				if(data.A1 ==125250 && data.A2 ==190500 && data.A3 ==350900 && data.B1 ==31375 && data.B2 ==145350 && data.B3 ==270700) {
					correct++;
		
			}

		}
		
		System.out.println("\n\n" + correct + " Correct runs out of " + tests );

	}

}
