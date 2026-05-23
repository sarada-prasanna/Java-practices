package com.org;

import java.util.BitSet;

public class Test1 {
	public static void main(String[] args) {
		BitSet bitSet1 = new BitSet(10);
		System.out.println(bitSet1);
		System.out.println(bitSet1.length());
		
		for(int i=0;i< 10 ;i++) {
			bitSet1.set(i);
		}
		System.out.println(bitSet1);
	}
}
