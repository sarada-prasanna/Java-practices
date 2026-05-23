package com.sg.in;

public class LinearSearching {
	public static int lineraSearch(int[] arr,int target) {
		for(int i =0;i<arr.length;i++) {
			if(arr[i] == target) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] arr = {5,6,3,7,8,2};
		int search = lineraSearch(arr, 2);
		System.out.println("Searching value at index "+search);
	}
}