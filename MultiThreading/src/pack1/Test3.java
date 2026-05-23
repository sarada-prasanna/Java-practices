package pack1;

class MyThread3 extends Thread
{
	@Override
	public void run() {
		for(int i=0;i<=10;i++)
		{
			Thread.yield();
			System.out.println("child thread" + i);
		}
	}
}
public class Test3 {
	public static void main(String[] args) {
		MyThread3 myThread3 = new MyThread3();
		myThread3.start();
	}
}
