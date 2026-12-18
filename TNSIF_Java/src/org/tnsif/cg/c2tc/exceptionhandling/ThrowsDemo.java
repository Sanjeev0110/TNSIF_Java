package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowsDemo 
{

	static void checkVotingAge(int age) throws Exception     // declares the exception
	{
		if (age < 18)
		{
			throw new Exception("Not eligible to vote");     // throws it
		}
		System.out.println("Eligible to vote");
	}

	public static void main(String[] args) {

		try
		{
			checkVotingAge(25);
			checkVotingAge(15);                              // throws here
		}
		catch (Exception e)                                  // the caller handles it
		{
			System.out.println("Error: " + e.getMessage());
		}

		System.out.println("Program ends");
	}

}