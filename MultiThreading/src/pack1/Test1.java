package pack1;

class MyThread1 extends Thread
{
	@Override
	public void start() {
		System.out.println("start method");
	}
	
	@Override
	public void run() {
		System.out.println("run method");
	}
	
}

class MyRunnable implements Runnable
{

	@Override
	public void run() {
		for(int i=0;i<=10;i++)
		{
			System.out.println("Runnable thread "+ i);
		}	
	}
}

public class Test1 {
	
	public static void main(String[] args) {
		MyThread1 myThread = new MyThread1();
		myThread.start();
		myThread.run();
		
		MyRunnable myRunnable = new MyRunnable();
		Thread t = new Thread(myRunnable);
		t.start();
	}

}
