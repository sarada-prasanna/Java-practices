package com.abstraction;

public class Car extends Vehicle
{
	private int noOfDoors;
	public Car(int noOfTires) 
	{
		super(noOfTires);
	}
	@Override
	public void makeStartSound() {
		System.out.println("vroom......");
	}
	@Override
	public void getSetGO() {
		System.out.println("going to place...");
		
	}

}
