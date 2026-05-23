package FactoryDP;

public class DevloperClient 
{
	public static void main(String[] args) {
		Employee employee1 = EmployeeFactory.getEmployee("ANDROID DEVELOPER");
		int e = employee1.salary();
		System.out.println(e);
		
		Employee employee2 = EmployeeFactory.getEmployee("web developer");
		int e2 = employee2.salary();
		System.out.println(e2);
	}

}
