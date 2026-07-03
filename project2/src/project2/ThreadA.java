package project2;

public class ThreadA extends Thread {
	private Data data;
	
	public ThreadA(Data data) { //so the thread can access the data
		this.data= data;
	}
	public void run() {
		
		funcA1();
		
		synchronized (data) {
			while(!data.B2Done){ //since A2 uses B2 it should only run after B2 is done 
				
				try {
					data.wait(); //releases the lock so avoids active waiting
				} catch (InterruptedException e) {
					System.out.println("Thread A interrupted");
				}
				
			}
		}
		
		funcA2();
		
		synchronized(data) {
			while(!data.B3Done) { //since A3 relies on B3 so it should only run after it is completed
				
				try {
					data.wait();
				} catch (InterruptedException e) {
					System.out.println("Thread A interrupted");
				}
				
			}
		}
		
		funcA3();
		
	}
	
	public void funcA1() { //setting up the function of A1
		data.A1 = SUM.sumval(500);
		
		synchronized(data) { //to update the shared data once A1 is completed
			
			data.A1Done = true;
			data.notifyAll();
		}
		
		System.out.println(" A1 has been completed = " + data.A1);
	}
	
	public void funcA2() { //follows the same structure as that of A1
		data.A2 = data.B2 + SUM.sumval(300);
		
		synchronized(data) {
			
			data.A2Done = true;
			data.notifyAll();
		}
		
		System.out.println(" A2 has been completed = " + data.A2);
	}
	
	public void funcA3() {
		data.A3 = data.B3 + SUM.sumval(400);
		
		synchronized(data) {
			
			data.A3Done = true;
			data.notifyAll();
		}
		
		System.out.println(" A3 has been completed = " + data.A3);
	}

}
