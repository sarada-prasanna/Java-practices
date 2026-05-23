package ThreadTest;

public class ThreadTest {
	public static void main(String[] args) {
		Thread t1 = new Test1();
		Thread t2 = new Test2();
		
		t1.start();
		t2.start();
	}
}
class Test1 extends Thread{
	@Override
	public void run() {
		System.out.println("Thread one");
	}
}
class Test2 extends Thread{
	@Override
	public void run() {
		System.out.println("Thread two");
	}
}


