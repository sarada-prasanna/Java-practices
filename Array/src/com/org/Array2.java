package com.org;

import java.util.Enumeration;
import java.util.Vector;

public class Array2 {
	public static void main(String[] args) {
		Vector<Integer> vector = new Vector<Integer>();
		for(int i=0;i<10;i++) {
			vector.addElement(i);
		}
		System.out.println(vector);
		
		Enumeration<Integer> enumeration = vector.elements();
		while(enumeration.hasMoreElements()) {
			System.out.println(enumeration.nextElement());
		}
	}
}
