package functionalIn;

import java.util.function.Predicate;

class MyPredicateImpl implements Predicate<String>{

	@Override
	public boolean test(String t) {
		System.out.println(t+" Hello java");
		return false;
	}
}

public class MyPredicate {
	public static void main(String[] args) {
		MyPredicateImpl impl = new MyPredicateImpl();
		impl.test("sarada");
		
		Predicate<String> pre = (s) ->{
			System.out.println("sarada " + s);
			return false;
		};
		
		pre.test("gudu");
	}
}
