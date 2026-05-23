package com.sg;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationInterface {
	public static void main(String[] args) {
		Enumeration<String> days;
		
		Vector<String> dayNames = new Vector<String>();
		dayNames.add("A");
		dayNames.add("B");
		
		days = dayNames.elements();
		while(days.hasMoreElements()) {
			System.out.println(days.nextElement());
		}
	}
}
