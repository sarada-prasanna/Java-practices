package exception;

public class Test2 {
	
	public static int m1()
	{
		try
		{
			System.out.println("try");
			//System.out.println(10/0);
			return 5;
		}
		catch (Exception e) 
		{
			//e.printStackTrace();
			System.out.println("catch");
			return 10;
		}
		finally {
			System.out.println("finally");
		}
	}
	
	public static void main(String[] args) 
	{
		System.out.println(m1());
		
	}
}
