package com.sg;

public class Test1 {
	public static void main(String[] args) {
		Number number = 10;
		System.out.println(number.getClass());
		
		Integer autoBoxing = 10;
		System.out.println(autoBoxing);
		
		@SuppressWarnings("removal")
		int autoUnBoxing = new  Integer(10);
		System.out.println(autoUnBoxing);
	}
}
