package org.tnsif.cg.c2tc.oops;

class BankAccount{
	double balance=10000;
	
	void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount Deposited:"+amount);
			System.out.println("balance:"+balance);
		}
		else {
			System.out.println("Invalid Deposit Amount");
		}
	}
	
	void withDraw(double amount) {
	    if (amount >= 1 && amount <= balance) {
	        balance = balance - amount;
	        System.out.println("Amount Withdraw:" + amount);
	        System.out.println("balance After Withdraw:" + balance);
	    } else {
	        System.out.println("Invalid amount or insufficient balance");
	    }
		}
	}



class SavingsAccount extends BankAccount{
	
	void calculateIntrest() {
		
		double rate=5.0;
		double interest=balance*rate/100;
		 
		balance=balance+interest;
		
		System.out.println("interest:"+interest);
		System.out.println("Total balance:"+balance);
					
	}
}


public class SingleLevelInheritanceDemo {

	public static void main(String[] args) {
		
		SavingsAccount obj=new SavingsAccount();
		obj.deposit(10000);
		obj.withDraw(500);
		obj.calculateIntrest();
		
		
		
	}

}
