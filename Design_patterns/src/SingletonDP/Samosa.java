package SingletonDP;

import java.io.Serializable;

public class Samosa implements Serializable
{
	//lazy way to create singleton object.
	private static Samosa samosa;
	private Samosa()
	{
//		if(samosa != null)
//		{
//			throw new RuntimeException("You are trying to breake singleton pattern");
//		}
//		else if(samosa == null)
//		{
//			throw new RuntimeException("Single ton pattern breakes");
//		}
	}
	
	public static Samosa getSamosa()
	{
		if(samosa == null)
		{
			synchronized (Samosa.class) 
			{
				if(samosa == null)
				{
					samosa = new Samosa();
				}
			}
		}
		return samosa;
	}
	
	
}
