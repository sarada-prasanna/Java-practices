package com.jaxb;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "user")
public class User {
	private String firstName;
	private String lastName;
	public User() {
	}
	public User(String firstName, String lastName) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	@XmlElement
	public String getFirstName() {
		return firstName;
	}
	
	@XmlElement
	public String getLastName() {
		return lastName;
	}
	
}
