package com.polymorphism;

public class Transportation
{
	public static void main(String[] args) {
		Car car = new Car();
		Vehicle vehicle = new Vehicle();
		
		Vehicle vCar = new Car();
		//Car cVehicle = (Car) new Vehicle();
		
		Object ref = new Vehicle();
		
		castTest(vehicle);
		castTest(car);
	}
	
	private static void castTest(Vehicle vehicle)
	{
		vehicle.start();
	}
}
