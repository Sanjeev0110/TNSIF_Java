package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {

	public static void main(String[] args) {

		int age = 15;

		try
		{
			if (age < 18)
			{
				throw new ArithmeticException("Not eligible to vote");
			}
			System.out.println("Eligible to vote");
		}
		catch (ArithmeticException e)
		{
			System.out.println("Error: " + e.getMessage());
		}

		System.out.println("Program ends");
	}

}



















