package exception;

public class Test1 {
	public static void main(String[] args) {
		try
		{
			System.out.println(10/0);
		} catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			
			//if we call this line of code then the finally block does not executed.
			//System.exit(0);
		}
		finally {
			System.out.println("finally block executed");
		}
	}
}
