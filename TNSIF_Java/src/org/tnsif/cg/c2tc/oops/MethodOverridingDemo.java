package org.tnsif.cg.c2tc.oops;

class Bank //parent class
{
	void getLoanInterestRate()
	{
		System.out.println("Bank loan interest rate: 10.0%");
	}
}

class SBIBank extends Bank //child class 1
{

	void getLoanInterestRate()
	{
		System.out.println("SBI loan interest rate: 8.5%");
	}
}

class HDFCBank extends Bank //child class 2
{
	
	void getLoanInterestRate()
	{
		System.out.println("HDFC loan interest rate: 9.5%");
	}
}

class ICICIBank extends Bank //child class 3
{
	
	void getLoanInterestRate()
	{
		System.out.println("ICICI loan interest rate: 9.0%");
	}
}

public class MethodOverridingDemo {

	public static void main(String[] args) {

		// Part 1: one object of each class
		Bank b = new Bank();
		SBIBank sbi = new SBIBank();
		HDFCBank hdfc = new HDFCBank();
		ICICIBank icici = new ICICIBank();

		b.getLoanInterestRate();
		sbi.getLoanInterestRate();
		hdfc.getLoanInterestRate();
		icici.getLoanInterestRate();

		System.out.println("-------------------------------");

		
	}

}