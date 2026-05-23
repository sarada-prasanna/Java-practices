package BuilderDesignPattern;

public class Main 
{
	public static void main(String[] args) 
	{
		User user = new User.UserBuilder().setEmailId("sarada@gmail.com").setUserName("sarada").setUserId("156").build();
		System.out.println(user);
		
		
		User user1 = new  User.UserBuilder().builder().setEmailId("gudu@gmail.com").setUserName("gudu").setUserId("1234").build();
		System.out.println(user1);
	}

}
