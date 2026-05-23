package gen;

class Generics<T extends Object>
{
	T object;
	public Generics(T object) {
		this.object = object;
	}
	
	public void show() {
		System.out.println("The type of object is "+object.getClass());
	}
	
	public T getObject() {
		return object;
	}
}

public class First {
	public static void main(String[] args) {
		Generics<String> g1 = new Generics<>("sarada");
		g1.show();
		System.out.println(g1.getObject());
		
		Generics<Integer> g2 = new Generics<>(10);
		g2.show();
		System.out.println(g2.getObject());
	}
}
