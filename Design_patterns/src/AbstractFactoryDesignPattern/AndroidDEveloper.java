package AbstractFactoryDesignPattern;

public class AndroidDEveloper implements Employee
{

	@Override
	public int salary() {
		return 5000;
	}

	@Override
	public String name() {
		String s = "ANDROID DEVELOPER";
		System.out.println("I am an android developer");
		return s;
	}

}
