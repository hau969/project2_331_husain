package Project2;

public class SynchronizedThreadApp {
	static int A1;
	static int A2;
	static int A3;
    static int B1;
	static int B2;
	static int B3;
	
	public static void main(String[] args) {
		int totalIteration = 10000; 
		System.out.println("Starting test for " + totalIteration + " iteratons");
		
		Coordinator coordinator = new Coordinator();
		
		for(int i = 1; i<= totalIteration; i++) {
			A1 = A2 = A3 = B1 = B2 = B3 = 0; 
			
			coordinator.reset();
			
			ThreadA taskA = new ThreadA(coordinator);
			ThreadB taskB = new ThreadB(coordinator);
			
			Thread threadA = new Thread(taskA);
			Thread threadB = new Thread(taskB);
			
			threadA.start();
			threadB.start();
			
			try {
				threadA.join();
				threadB.join();
			}
			
			catch(InterruptedException ex) {
				System.out.println("Main thread interrupted");
			}
			
			if (A1 != 125250 || B1 != 31375 || B2 != 145350 || A2 != 190500 || B3 != 270700 || A3 != 350900) {
                System.out.println(" Synchronization Failed at iteration: " + i);
                System.out.printf("Values: A1=%d, B1=%d, B2=%d, A2=%d, B3=%d, A3=%d%n", A1, B1, B2, A2, B3, A3);
                return; // Break immediately if data corruption or a race condition leaks through
            }
			
			
		}
		System.out.println("All " + totalIteration + " iterations completed successfully!");
        System.out.println("Final validated values across all iterations match target variables precisely:");
        System.out.println("----------------------------------------");
        System.out.println("A1 (expected: 125250)  Actual: " + A1);
        System.out.println("B1 (expected: 31375)   Actual: " + B1);
        System.out.println("B2 (expected: 145350)  Actual: " + B2);
        System.out.println("A2 (expected: 190500)  Actual: " + A2);
        System.out.println("B3 (expected: 270700)  Actual: " + B3);
        System.out.println("A3 (expected: 350900)  Actual: " + A3);
        System.out.println("----------------------------------------");
		
	}
	
	

}

class ThreadA implements Runnable{
	private final Coordinator coordinator;
	
	public ThreadA(Coordinator coordinator) {
		this.coordinator = coordinator;
	}
	
	public void run() {
		try {
			SynchronizedThreadApp.A1 = MathUtils.summation(500);
            coordinator.advancedState(2);
            
            coordinator.waitForState(3);
            SynchronizedThreadApp.A2 = SynchronizedThreadApp.B2 + MathUtils.summation(300);
            coordinator.advancedState(4);
            
            coordinator.waitForState(5);
            SynchronizedThreadApp.A3 = SynchronizedThreadApp.B3 + MathUtils.summation(400);
          
            
		}
		catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}


class ThreadB implements Runnable{
	private final Coordinator coordinator;
	
	public ThreadB(Coordinator coordinator) {
		this.coordinator = coordinator;
	}
	
	public void run() {
		try {
			SynchronizedThreadApp.B1 = MathUtils.summation(250);
            
            
            coordinator.waitForState(2);
            SynchronizedThreadApp.B2 = SynchronizedThreadApp.A1 + MathUtils.summation(200);
            coordinator.advancedState(3);
            
            coordinator.waitForState(4);
            SynchronizedThreadApp.B3 = SynchronizedThreadApp.A2 + MathUtils.summation(400);
            coordinator.advancedState(5);
          
            
		}
		catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
