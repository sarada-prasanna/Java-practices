package pack1;

public class Test2 {
	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		
		Thread.currentThread().setName("sarada");
		System.out.println(Thread.currentThread().getName());
	}
}
