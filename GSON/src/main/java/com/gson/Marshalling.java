package com.gson;

import com.google.gson.Gson;

public class Marshalling {
	public static void main(String[] args) {
		User user = new User("Sarada","gudu");
		Gson gson = new Gson();
		String json = gson.toJson(user);
		System.out.println(json);
	}
}
