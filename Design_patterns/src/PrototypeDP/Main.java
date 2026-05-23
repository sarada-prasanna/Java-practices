package PrototypeDP;

public class Main 
{
	public static void main(String[] args) throws CloneNotSupportedException
	{
		NetworkConnection connection = new NetworkConnection();
		connection.setIP("192.168.4.4");
		connection.loadImportantData();
		System.out.println(connection);
		
		//we want new object
		NetworkConnection connection2 =(NetworkConnection) connection.clone();
		System.out.println(connection2);
		
	}
}
