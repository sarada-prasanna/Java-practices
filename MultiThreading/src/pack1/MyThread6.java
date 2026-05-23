package pack1;

public class MyThread6 extends Thread
{
	private Counter counter;

	public MyThread6(Counter counter) {
		super();
		this.counter = counter;
	}
	@Override
	public void run() {
		for(int i=0;i<=100;i++) {
			counter.increament();
		}
	}
	

}
