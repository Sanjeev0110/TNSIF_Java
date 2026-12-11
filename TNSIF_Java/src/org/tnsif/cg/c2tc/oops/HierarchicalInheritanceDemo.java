package org.tnsif.cg.c2tc.oops;

class BankAccount2 //parent class
{
	double balance = 10000;

	void deposit(double amount)
	{
		if (amount > 0)
		{
			balance = balance + amount;
			System.out.println("Deposit successful");
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
}

class SavingAccount extends BankAccount2 //sub class 1
{
	void calculateInterest()
	{
		double interest = balance * 5 / 100;
		balance = balance + interest;
		System.out.println("Interest: " + interest);
		System.out.println("Balance with interest: " + balance);
	}
}

class CurrentAccount extends BankAccount2 //sub class 2
{
	void withDraw(double amount)
	{
		double overdraftLimit = 10000;

		if (amount <= balance + overdraftLimit)
		{
			balance = balance - amount;
			System.out.println("Withdraw successful");
			System.out.println("balance: " + balance);
		}
		else
		{
			System.out.println("Overdraft limit exceeded");
		}
	}
}

public class HierarchicalInheritanceDemo {

	public static void main(String[] args) {

		// Object of the first child class
		System.out.println("===== Saving Account =====");
		
		SavingAccount sa = new SavingAccount();
		
		System.out.println("Opening balance: " + sa.balance);
		sa.deposit(5000);                          // inherited from BankAccount2
		System.out.println("Balance after deposit: " + sa.balance);
		sa.calculateInterest();                    // SavingAccount's own method

		// Object of the second child class
		System.out.println("===== Current Account =====");
		
		CurrentAccount ca = new CurrentAccount();
		
		System.out.println("Opening balance: " + ca.balance);
		ca.deposit(2000);                          // inherited from BankAccount2
		System.out.println("Balance after deposit: " + ca.balance);
		ca.withDraw(30000);                        // uses the overdraft
		ca.withDraw(5000);                         // overdraft limit exceeded
	}

}