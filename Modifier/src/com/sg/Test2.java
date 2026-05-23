package com.sg;

public class Test2 {
	public Test2() {
		System.out.println("constructor call...");
	}
	
	static {
		System.out.println("Statci method called");
	}
	
	{
		System.out.println("no static called ");
	}
	public static void main(String[] args) {
		Test2 test2 = new Test2();
		System.out.println(test2);
	}

}
