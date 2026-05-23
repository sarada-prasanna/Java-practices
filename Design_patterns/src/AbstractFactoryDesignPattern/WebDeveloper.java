package AbstractFactoryDesignPattern;

public class WebDeveloper implements Employee{

	@Override
	public int salary() {
		return 30000;
	}

	@Override
	public String name() {
		String s = "WEB DEVELOPER";
		System.out.println("I am a web developer");
		return s;
	}

}
