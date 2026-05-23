package com.sg;

public class C extends A{
	public static void main(String[] args) {
		A a = new A();
		A.m1();
		System.out.println(a);
		
		C c = new C();
		A.m1();
		System.out.println(c);
	}
}

