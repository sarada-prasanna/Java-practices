package IteratorDP;

public class Main {
	public static void main(String[] args) 
	{
		UserManagement management = new UserManagement();
		management.addUser(new User("1", "aaa"));
		management.addUser(new User("2", "bbb"));
		management.addUser(new User("3", "ccc"));
		management.addUser(new User("4", "ddd"));
		management.addUser(new User("5", "eee"));
		
		MyIterator myIterator = management.getIterator();
		while(myIterator.hasNext())
		{
			User user = (User) myIterator.next();
			
			System.out.println(user.getUserId());
			System.out.println(user.getUserName());
			System.out.println("------------------");
		}

	}
}
