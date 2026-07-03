package project2;

public class ThreadB extends Thread{ //this was created almost identical to thread A with the respective difference 
	private Data data;
	
	public ThreadB(Data data) {
		this.data = data;
	}
	
	public void run() {
		
		funcB1();
		
		synchronized(data) {
			while(!data.A1Done) {
				
				try {
					data.wait();
				} catch (InterruptedException e) {
					System.out.println(" Thread B interrupted ");
				}
			}
		}
		
		funcB2();
		
		synchronized(data) {
			while(!data.A2Done) {
				
				try {
					data.wait();
				} catch (InterruptedException e) {
					System.out.println(" Thread B interrupted ");
				}
			}
			
		}
		
		funcB3();
	}
	
	public void funcB1() {
		data.B1 = SUM.sumval(250);
		
		synchronized(data) {
			data.B1Done = true;
			data.notifyAll();
			
		}
		System.out.println(" B1 has been completed= " + data.B1);
	}
	
	public void funcB2() {
		data.B2 = data.A1 + SUM.sumval(200);
		
		synchronized(data) {
			data.B2Done = true;
			data.notifyAll();
			
		}
		System.out.println(" B2 has been completed= " + data.B2);
	}
	
	public void funcB3() {
		data.B3 = data.A2 + SUM.sumval(400);
		
		synchronized(data) {
			data.B3Done = true;
			data.notifyAll();
			
		}
		System.out.println(" B3 has been completed= " + data.B3);
	}

}
