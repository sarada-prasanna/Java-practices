package com.org;

class Outer1{
	public static class Inner{
		void display() {
			System.out.println("Static nested class");
		}
	}
}
public class StaticNestedClass {
	public static void main(String[] args) {
		Outer1.Inner obj = new Outer1.Inner();
		obj.display();
	}
}
