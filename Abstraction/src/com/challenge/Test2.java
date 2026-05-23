package com.challenge;

public class Test2 
{
	public static void main(String[] args) {
		Circle circle = new Circle(2);
		Square square = new Square(10.3);
		
		System.out.println(circle.calculateArea());
		System.out.println(square.calculateArea());
	}

}
