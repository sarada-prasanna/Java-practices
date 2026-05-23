package pack1;

class Display
{
	public synchronized void wish(String name) {
		for(int i=0;i<=10;i++) {
			System.out.println("Good morning " +i);
			try{
				Thread.sleep(3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}

class MyThread5 extends Thread{
	Display display;
	String name;
	
	public MyThread5(Display display,String name) {
		this.display = display;
		this.name = name;
	}
	
	@Override
	public void run() {
		display.wish(name);
	}
}

public class Test4 {
	public static void main(String[] args) {
		Display display = new Display();
		MyThread5 myThread5 = new MyThread5(display, "gudu");
		MyThread5 myThread52 = new MyThread5(display, "sarada");
		
		myThread5.start();
		myThread52.start();
	}

}
