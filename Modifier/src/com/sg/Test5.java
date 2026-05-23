package com.sg;

public class Test5 {
	static Test5 test5 = new Test5();
	
	private Test5() {
		
	}
	public static Test5 getTest() {
		return test5;
	}
	
	public static void main(String[] args) {
		Test5 t1 = Test5.getTest();
		Test5 t2 = Test5.getTest();
		Test5 t3 = Test5.getTest();
		
		System.out.println(t1.equals(t2));
		System.out.println(t1 == t2);
		System.out.println(t1 == t3);
	}
}
