package org.tnsif.cg.c2tc.oops;

abstract class ATM
{
	void welcomeMessage()  //concrete method
	{
		System.out.println("------Welcome to the ATM---------");
	}
	abstract void insertCard(); //abstract
	abstract void enterPin();
	abstract void withDraw();
	abstract void checkBalance();
	
}

class SBI extends ATM
{

	@Override
	void insertCard() {
		System.out.println("Card inserted successfully");
		
	}

	@Override
	void enterPin() {
		System.out.println("Pin entered sucessfully");
		
	}

	@Override
	void withDraw() {
		System.out.println("Enter ythe amount to withdraw");
		System.out.println("Please collect the cash");
		
	}

	@Override
	void checkBalance() {
		System.out.println("Your balance is displayed");
		
	}
	
}

public class AbstractionDemo {

	public static void main(String[] args) {
		 ATM sbi=new SBI();
		 sbi.welcomeMessage();
		 sbi.insertCard();
		 sbi.enterPin();
		 sbi.withDraw();
		 sbi.checkBalance();
		
	}

}