package com.sg;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetInterfaceTest {
	public static void main(String[] args) {
		Set<Integer> set1 = new HashSet<Integer>();
		System.out.println(set1);
		
		Set<Integer> set2 = new TreeSet<Integer>();
		System.out.println(set2);
		
		Set<Integer> set3 = new LinkedHashSet<Integer>();
		System.out.println(set3);
		
	}
}
