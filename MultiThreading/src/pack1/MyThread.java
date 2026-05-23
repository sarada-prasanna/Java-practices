package pack1;

class TH extends Thread
{
	@Override
	public void run() {
		for(int i=0;i<=10;i++)
		{
			System.out.println("Chiled Thread "+i);
		}
	}
}
public class MyThread
{
	public static void main(String[] args) {
		
		TH t = new TH();
		
		for(int i=0;i<=10;i++)
		{
			System.out.println("main thread");
		}
		
		t.start();
	}
}
