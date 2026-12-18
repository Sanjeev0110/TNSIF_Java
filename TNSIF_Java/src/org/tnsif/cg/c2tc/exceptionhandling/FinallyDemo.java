package org.tnsif.cg.c2tc.exceptionhandling;

public class FinallyDemo {

	public static void main(String[] args) {

		try
		{
			int data = 10 /10;
			System.out.println(data);
		}
		catch (ArithmeticException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("Finally block always runs");
		}

		System.out.println("Program ends");
	}

}