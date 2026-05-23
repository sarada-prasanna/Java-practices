package lambda;

interface T1{
	void m1();
}
interface T2 extends T1{
	void m2();
}
class Hello implements T2{
	@Override
	public void m1() {
		
	}
	@Override
	public void m2() {
		
	}
}

public class Test2 {
	public static void main(String[] args) {
		T1 t1 = () -> System.out.println("hello");
		t1.m1();
	}
}
