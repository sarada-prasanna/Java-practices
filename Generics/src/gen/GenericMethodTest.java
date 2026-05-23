package gen;

public class GenericMethodTest {
	public static <E> void input(E[] inputData){
		for(E element : inputData) {
			System.out.printf("%s ",element);
		}
		System.out.println();
	}
	public static void main(String[] args) {
		
		Double[] data = {10.2,30.5};
		input(data);
		
	}
}
