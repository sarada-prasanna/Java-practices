package com.org;

import java.util.Scanner;

public class Array1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter array size ");
		
		int n = scanner.nextInt();
		int[] arr = new int[n];
		
		System.out.println("Enter array element ");
		for(int i = 0;i<arr.length;i++) {
			arr[i] = scanner.nextInt();
		}
		
		System.out.println("Print array element ");
		for(int i = 0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		scanner.close();
	}
}
