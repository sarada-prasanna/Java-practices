package com.org;

public class Main {
	public static void main(String[] args) {
		Status s = Status.SUCCESS;
		System.out.println("Code "+ s.getCode());
		System.out.println("Message "+s.getMessage());
		
		for(Status status : Status.values()) {
			System.out.println(status.getCode());
			System.out.println(status.getMessage());
			System.out.println(status.getTitle());
		}
	}
}
