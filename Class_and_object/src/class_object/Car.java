package class_object;

public class Car 
{
	int noOfWheels;
	
	String color;
	
	float maxSpeed;
	
	float currentFuelInLiters;
	
	int noOfSeats;
	
	public void driver()
	{
		if(currentFuelInLiters == 0)
		{
			System.out.println("car is out of fuel");
		}
		else if(currentFuelInLiters < 5)
		{
			System.out.println("car is in reserved mode");
			currentFuelInLiters--;
		}
		System.out.println("car is driving");
	}
	
	public void addFuel(float fuel)
	{
		currentFuelInLiters += fuel;
	}

	public float getCurrentFuelLevel()
	{
		return currentFuelInLiters;
	}
}
