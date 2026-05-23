package com.org;

class Outer2{
	void outerMethod() {
		int x = 10;
		class LocalInner{
			void print() {
				System.out.println("Local inner , x = "+x);
			}
		}
		LocalInner inner = new LocalInner();
		inner.print();
	}
}
public class LocalInnerClass {
	public static void main(String[] args) {
		Outer2 outer2 = new Outer2();
		outer2.outerMethod();
	}
}
