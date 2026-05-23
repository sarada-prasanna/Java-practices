package org.pack;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionExample {
	public static void main(String[] args) throws Exception //InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException, ClassNotFoundException, NoSuchFieldException 
	{
		Class<?> cls = Class.forName("MyClass");
		//Create an instance
		Object obj = cls.getDeclaredConstructor().newInstance();
		
		//Access method
		Method method = cls.getDeclaredMethod("sayHello");
		method.invoke(obj);
		
		//Access private field
		Field field = cls.getDeclaredField("message");
		field.setAccessible(true);
		field.set(obj, "Hello via reflection");
		System.out.println(field.get(obj));
	}
}
class MyClass{
	private String message = "initial Message";
	public void sayHello() {
		System.out.println("hello World!");
	}
}