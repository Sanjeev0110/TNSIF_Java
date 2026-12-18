package org.tnsif.cg.c2tc.exceptionhandling;

public class StringIndexOutOfBoundsExceptionDemo {

	public static void main(String[] args) {

		String name = "Java";                        // length 4, valid indexes: 0, 1, 2, 3

		System.out.println("Program started");

		try
		{
			System.out.println("charAt(0) = " + name.charAt(0));
			System.out.println("charAt(3) = " + name.charAt(3));
			System.out.println("charAt(10) = " + name.charAt(10));    // StringIndexOutOfBoundsException
			System.out.println("This line is skipped");
		}
		catch (StringIndexOutOfBoundsException e)
		{
			System.out.println("Invalid position in the String");
			System.out.println("Reason: " + e.getMessage());
		}

		System.out.println("Program continues");
	}

}