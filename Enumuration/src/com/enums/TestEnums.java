package com.enums;

public class TestEnums {
	public static void main(String[] args) {
		TrafficLight color = TrafficLight.RED;
		color = TrafficLight.GREEN;
		System.out.println(color);
		
		Grade grades = Grade.valueOf("D");
		for(Grade g : Grade.values()) {
			System.out.println(g);
		}
	}
}
