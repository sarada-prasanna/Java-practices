package com.sg;

import java.io.Serializable;

public class Employee implements Serializable{
	private static final long serialVersionUID = 1L;
	
	
	private String name;
	private String address;
	private transient int ssn;
	
	

}
