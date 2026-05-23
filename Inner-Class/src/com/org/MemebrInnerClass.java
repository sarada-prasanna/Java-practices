package com.org;

class Outer{
	private String msg = "Hello";
	class Inner{
		void show() {
			System.out.println(msg);
		}
	}
	void callInner() {
		Inner inner = new Inner();
		inner.show();
	}
}
public class MemebrInnerClass {
	public static void main(String[] args) {
		Outer outer = new Outer();
		outer.callInner();
	}
}
