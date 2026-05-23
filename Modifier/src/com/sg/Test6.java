package com.sg;

public class Test6 {
	
	private int value;

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}
	public static void main(String[] args) {
		Test6 test6 = new Test6();
		test6.setValue(6);
		System.out.println(test6.getValue());
	}

}
