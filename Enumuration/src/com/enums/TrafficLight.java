package com.enums;

public enum TrafficLight {
	RED("stop"),
	GREEN("go"),
	YELLOW("caution");
	
	private final String action;
	
	TrafficLight(String action) 
	{
		this.action = action;
	}
}
