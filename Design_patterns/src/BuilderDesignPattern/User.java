package BuilderDesignPattern;

public class User
{
	private final String userid;
	private final String name;
	private final String email;
	
	private User(UserBuilder builder)
	{
		this.userid = builder.userId;
		this.name = builder.userName;
		this.email = builder.emailId;
	}

	public String getUserid() {
		return userid;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}
	
	//inner class to create object
	public static class UserBuilder
	{
		private String userId;
		private String userName;
		private String emailId;
		
		public UserBuilder()
		{
			
		}
		
		public static UserBuilder builder()
		{
			return new UserBuilder();
		}
		
		public UserBuilder setUserId(String userId) {
			this.userId = userId;
			return this;
		}
		public UserBuilder setUserName(String userName) {
			this.userName = userName;
			return this;
		}
		public UserBuilder setEmailId(String emailId) {
			this.emailId = emailId;
			return this;
		}
		
		public User build()
		{
			User user = new User(this);
			return user;
		}
		
	}

	@Override
	public String toString() {
		return "User [userid=" + userid + ", name=" + name + ", email=" + email + "]";
	}
}
