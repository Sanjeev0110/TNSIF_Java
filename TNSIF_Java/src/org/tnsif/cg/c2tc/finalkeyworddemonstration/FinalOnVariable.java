package org.tnsif.cg.c2tc.finalkeyworddemonstration;

class BankAccount
{
	final String accountNumber;                 // final: set once in the constructor
	static final double MIN_BALANCE = 1000;     // constant: shared and fixed
	double balance;                             // normal variable: changes with every transaction

	BankAccount(String accountNumber, double balance)
	{
		this.accountNumber = accountNumber;     // the one allowed assignment
		this.balance = balance;
	}

	void withdraw(double amount)
	{
		if (balance - amount >= MIN_BALANCE)
		{
			balance = balance - amount;
			System.out.println("Withdrawn: " + amount + " | Balance: " + balance);
		}
		else
		{
			System.out.println("Cannot withdraw " + amount + ". Minimum balance is " + MIN_BALANCE);
		}
	}

	void show()
	{
		System.out.println("Account: " + accountNumber + " | Balance: " + balance);
	}
}

public class FinalOnVariable {

	public static void main(String[] args) {

		BankAccount acc = new BankAccount("ACC1001", 5000);
		acc.show();

		acc.withdraw(4500);       
		acc.withdraw(3000);    

		// acc.accountNumber = "ACC9999";        // ERROR: cannot assign a value to a final variable
		// BankAccount.MIN_BALANCE = 0;          // ERROR: cannot assign a value to a final variable

		acc.show();
	}

}