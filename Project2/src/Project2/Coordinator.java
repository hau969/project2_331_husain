package Project2;

public class Coordinator {
	private int state = 1; 
	
	public synchronized void waitForState(int expectedState) throws InterruptedException{
		while(this.state != expectedState) {
			wait();
		}
	}
	
	public synchronized void advancedState(int nextState) {
		this.state = nextState;
		notifyAll();
	}
	
	public synchronized void reset() {
		this.state = 1;
	}

}
