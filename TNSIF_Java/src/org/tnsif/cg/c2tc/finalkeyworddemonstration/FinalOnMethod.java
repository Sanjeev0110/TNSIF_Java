package org.tnsif.cg.c2tc.finalkeyworddemonstration;

class Bank
{
	final void showRules()                       // final: children can't override it
	{
		System.out.println("RBI rules apply to every bank");
	}

	void getLoanRate()                           // normal: children can override it
	{
		System.out.println("Bank loan rate: 10%");
	}
}

class SBI extends Bank
{

	void getLoanRate()
	{
		System.out.println("SBI loan rate: 8.5%");
	}
}

public class FinalOnMethod {

	public static void main(String[] args) {

		SBI sbi = new SBI();
		sbi.showRules();                         // inherited, works normally
		sbi.getLoanRate();                       // overridden version runs
	}

}