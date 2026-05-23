package examples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortEmployee {
	public static void main(String[] args) {
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(new Employee(1, "sarada", 20, 20000));
		employees.add(new Employee(2, "papu", 30, 30000));
		employees.add(new Employee(3, "bapi", 40, 40000));
		employees.add(new Employee(4, "bulu", 50, 50000));
		employees.add(new Employee(5, "dipak", 60, 60000));
		
		Collections.sort(employees,new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				return (int) (o2.getSalary() - o1.getSalary());
			}
		});
		System.out.println(employees);

	}
}
class MySort implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		return (int) (o2.getSalary() - o1.getSalary());
	}
	
}
