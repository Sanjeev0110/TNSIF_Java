package org.tnsif.cg.c2tc.exceptionhandling;

public class NullPointerExceptionDemo {

	public static void main(String[] args) {

		String name = null;                          // points to no object

		System.out.println("Program started");

		try
		{
			System.out.println("Length: " + name.length());    // NullPointerException
		}
		catch (NullPointerException e)
		{
			System.out.println("name is null, cannot call length()");
		}
         
		System.out.println("Program continues");
	}

}