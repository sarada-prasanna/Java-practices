package functionalIn;

@FunctionalInterface
interface Shape{
	void draw(String data);
}
class Rectangle implements Shape{

	@Override
	public void draw(String data) {
		System.out.println(data+" draw rectangle");
	}
}
public class ShapeImpl {
	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle();
		rectangle.draw("gudu");
		
		Shape shape = (data) -> System.out.println(data+ " hello");
		shape.draw("sarada");
	}
}
