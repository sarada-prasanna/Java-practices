package com.org;

import java.util.Arrays;

public class Array3 {
	public static void main(String[] args) {
		int[] arr = {20,1,302,3,4,20,2};
		Arrays.sort(arr);
		
		System.out.println("-------------------");
		
		for(int a : arr) {
			System.out.println(a);
		}
		System.out.println(arr[0]);
		
		
	}
}
