package org.com;

import java.lang.reflect.Field;
import java.util.GregorianCalendar;

public class Test3 {
	public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException {
		GregorianCalendar gregorianCalendar = new GregorianCalendar();
		System.out.println(gregorianCalendar.clone());
		Object clone = gregorianCalendar.clone();
		System.out.println(clone.toString());
		
		for(Field field : clone.getClass().getDeclaredFields()) {
			field.setAccessible(true);
			Object value = field.get(clone);
			System.out.println(field.getName()+ " = "+value);
		}
	}
}
