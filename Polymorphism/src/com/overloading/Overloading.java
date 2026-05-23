package com.overloading;

public class Overloading {
	
	public int sum(int a,int b)
	{
		return a+b;
	}
	
	public static void main(String[] args) {
		Overloading overloading = new Overloading();
		
		int sum = overloading.sum(5, 10);
	}
}
