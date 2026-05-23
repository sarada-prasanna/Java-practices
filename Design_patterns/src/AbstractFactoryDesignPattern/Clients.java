package AbstractFactoryDesignPattern;

public class Clients {
	public static void main(String[] args) {
		Employee e = EmployeeFactory.getEmployee(new AndroidDevFactory());
		e.name();
		int i = e.salary();
		System.out.println(i);
		
		Employee e2 = EmployeeFactory.getEmployee(new WebDevFactory());
		e2.name();
		System.out.println(e2.salary());
	}
}
