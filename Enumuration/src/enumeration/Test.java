package enumeration;

import java.util.Enumeration;
import java.util.Vector;

public class Test {
	public static void main(String[] args) {
		Enumeration<String> days;
		Vector<String> day = new Vector<String>();
		day.add("s");
		day.add("m");
		
		days = day.elements();
		while(days.hasMoreElements()) {
			System.out.println(days.nextElement());
		}
		
	}
}
