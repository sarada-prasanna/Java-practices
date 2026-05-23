package com.org;

import java.util.StringTokenizer;

public class Str1 {
	public static void main(String[] args) {
		StringTokenizer tokenizer = new StringTokenizer("dsljvhjsvhj ip	fhrwoifh");
		while(tokenizer.hasMoreElements()) {
			System.out.println(tokenizer.nextElement());
		}
	}
}
