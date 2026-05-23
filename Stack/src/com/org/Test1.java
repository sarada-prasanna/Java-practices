package com.org;

import java.util.Stack;

public class Test1 {
	public static void main(String[] args) {
		Stack<Integer> integers = new Stack<Integer>();
		System.out.println(integers.capacity());
		integers.push(10);
		System.out.println(integers.capacity());
		System.out.println(integers.clone());
	}
}
