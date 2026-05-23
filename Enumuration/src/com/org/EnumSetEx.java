package com.org;

import java.util.EnumSet;

enum AAA{
	A,B,C,D,E,F
}
public class EnumSetEx {
	public static void main(String[] args) {
		EnumSet<AAA> w = EnumSet.range(AAA.A, AAA.F);
		System.out.println("----------");
		for(AAA a : w) {
			System.out.println(a);
		}
	}
}
