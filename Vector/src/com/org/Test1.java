package com.org;

import java.util.Vector;

public class Test1 {
	public static void main(String[] args) {
		Vector<String> vector = new Vector<String>();
		System.out.println(vector.size());
		System.out.println(vector.capacity());
		
		System.out.println("-------------------");
		
		vector.add("sarada");
		System.out.println(vector.size());
		System.out.println(vector.capacity());
		
		System.out.println("-------------------");
		
		Vector<Integer> vector2 = new Vector<Integer>();
		System.out.println(vector2.size());
		System.out.println(vector2.capacity());
		
		
	}
}
