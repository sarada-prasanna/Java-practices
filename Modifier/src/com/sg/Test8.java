package com.sg;

public class Test8 {
	public static void main(String[] args) throws Throwable {
		Test8 t = new Test8();
		
		System.out.println(t.hashCode());
		System.out.println(t.toString());
		t.finalize();
	}

}
