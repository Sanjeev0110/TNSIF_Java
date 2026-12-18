package org.tnsif.cg.c2tc.exceptionhandling;

public class ArrayIndexOutOfBoundsExceptionDemo {

	public static void main(String[] args) {

		int[] marks = {80, 65, 90};                  // valid indexes: 0, 1, 2
        
		System.out.println("Program Started");
		
		try
		{
			System.out.println("marks[0] = " + marks[0]);
			System.out.println("marks[2] = " + marks[2]);
			System.out.println("marks[3] = " + marks[3]);      // ArrayIndexOutOfBoundsException
			System.out.println("This line is skipped");
		}
		catch (ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Invalid index");
			System.out.println("Reason: " + e.getMessage());
		}

		System.out.println("Program continues");
	}

}


