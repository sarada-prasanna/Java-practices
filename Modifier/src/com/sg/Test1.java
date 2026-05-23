package com.sg;

public class Test1 {
	{
		System.out.println("Hello non static block");
	}
	static {
		System.out.println("Hello static block - 3");
	}
	static {
		System.out.println("Hello static block - 1");
	}
	public static void main(String[] args) {
		System.out.println("main methode");
		Test1 test1 = new Test1();
	}
	static {
		System.out.println("Hello static block - 2");
	}
}
