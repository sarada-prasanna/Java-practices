package com.sg;

public class Test7 {
	private double balance;
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double getBalance() {
		return balance;
	}
	public static void main(String[] args) {
		Test7 t1 = new Test7();
		t1.setBalance(134343);
		System.out.println(t1.getBalance());
	}

}
