package pack1;

public class Test5 {
	public static void main(String[] args) {
		Counter counter = new Counter();
		MyThread6 t1 = new MyThread6(counter);
		MyThread6 t2 = new MyThread6(counter);
		
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		System.out.println(counter.getCount());
	}

}
