package SingletonDP;

public class Jalebi 
{
	//eager way to create singleton object
	
	private static Jalebi jalebi = new Jalebi();
	
	public static Jalebi getJalebi()
	{
		return jalebi;
	}

}
