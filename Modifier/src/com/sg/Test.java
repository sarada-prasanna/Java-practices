package com.sg;

public class Test {
	private Test(){
		System.out.println("Hello");
	}
	public static void main(String[] args) {
		Test test = new Test();
		System.out.println(test);
	}
}
