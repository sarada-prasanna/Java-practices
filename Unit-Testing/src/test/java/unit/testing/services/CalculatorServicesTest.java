package unit.testing.services;

import java.util.Date;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculatorServicesTest {
	@BeforeClass
	public static void init() {
		System.out.println("Before all test cases : ");
		System.out.println("Started test  : "+new Date());
	}
	@Before
	public void beforeEach() {
		System.out.println("Before each test case");
	}
	@Test
	public void addTwoNumbersTest() {
		System.out.println("test for add two numbers");
		int twoNumbers = CalculatorServices.addTwoNumbers(10, 20);
		int expected = 30;
		Assert.assertEquals(expected, twoNumbers);
	}
	
	@Test
	public void sumAnyNumberTest() {
		System.out.println(" test sum any numbers");
		int sumAnyNumbers = CalculatorServices.sumAnyNumbers(1,2,3,4,5);
		int expected = 15;
		Assert.assertEquals(expected, sumAnyNumbers);
	}
	@AfterClass
	public static void cleanup() {
		System.out.println("After all test cases : ");
		System.out.println("End test cases : "+new Date());
		
	}
	}
