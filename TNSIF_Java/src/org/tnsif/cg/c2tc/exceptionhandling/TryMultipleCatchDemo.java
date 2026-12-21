package org.tnsif.cg.c2tc.exceptionhandling;

public class TryMultipleCatchDemo
{

	public static void main(String[] args)
	{

		int[] arr = new int[4];

		try {
			
			arr[5] = 10;     // throws ArrayIndexOutOfBoundsException
			int x = 50 / 0;   // never reached, because the line above already failed 
		
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index is out of bounds:"+e.getMessage());
			
		} catch (ArithmeticException e)
		
		{
			System.out.println("Cannot divide by zero"+e.getMessage());
		}
	}
}





