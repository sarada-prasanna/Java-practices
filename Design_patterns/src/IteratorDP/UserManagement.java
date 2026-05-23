package IteratorDP;

import java.util.ArrayList;

public class UserManagement {
	private ArrayList<User> userList = new ArrayList<User>();
	
	public void addUser(User user){
		userList.add(user);
	}
	
	public User getuser(int index) {
		return userList.get(index);
	}
	
	public MyIterator getIterator()
	{
		return new MyIteratorImpl(userList);
	}

}
