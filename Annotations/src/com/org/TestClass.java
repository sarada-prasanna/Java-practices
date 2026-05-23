package com.org;

@interface MyAnnotation{
	String value();
	int count() default 1;
}

@MyAnnotation(value = "Example" , count = 3)
public class TestClass {
	public static void main(String[] args) {
		System.out.println("Hello");
	}
}
