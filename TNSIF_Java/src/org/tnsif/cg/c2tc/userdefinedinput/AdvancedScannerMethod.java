package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class AdvancedScannerMethod {

	public static void main(String[] args) {

		// 1. useDelimiter() with if/else on the balance
		Scanner record = new Scanner("ACC1001,Ravi Kumar,45250.75");
		record.useDelimiter(",");
		String accNo = record.next();
		String name = record.next();    
		double balance = record.nextDouble();

		System.out.println("Account : " + accNo);
		System.out.println("Name    : " + name);
		System.out.println("Balance : " + balance);

		if (balance >= 1000)
		{
			System.out.println("Minimum balance maintained");
		}
		else
		{
			System.out.println("Below minimum balance");
		}

		System.out.println("-------------------------");

		// 2. while + hasNext() with if/else on each transaction
		Scanner statement = new Scanner("DEPOSIT 5000 WITHDRAW 1200 DEPOSIT 750 WITHDRAW 20000");
		double current = 10000;

		while (statement.hasNext())
		{
			String action = statement.next();
			double amount = statement.nextDouble();

			if (action.equals("DEPOSIT"))
			{
				current = current + amount;
				System.out.println("DEPOSIT " + amount + " -> balance " + current);
			}
			else
			{
				if (amount <= current)
				{
					current = current - amount;
					System.out.println("WITHDRAW " + amount + " -> balance " + current);
				}
				else
				{
					System.out.println("Insufficient balance for withdrawal of " + amount);
				}
			}
		}
		System.out.println("Final balance: " + current);

		System.out.println("-------------------------");

		// 3. findInLine() with if/else on the result
		Scanner sms = new Scanner("Rs.2500 debited from A/c XX4321");
		String account = sms.findInLine("XX\\d{4}");

		if (account != null)
		{
			System.out.println("SMS account: " + account);
		}
		else
		{
			System.out.println("No account number found");
		}

		record.close();
		statement.close();            
		sms.close();
	}

}




















