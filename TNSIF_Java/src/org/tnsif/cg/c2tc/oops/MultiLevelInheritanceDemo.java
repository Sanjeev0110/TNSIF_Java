package org.tnsif.cg.c2tc.oops;

class BankAccount1   //Super class
{
	double balance=50000;
	
	void checkBalance()
	{
		System.out.println("Balance "+balance);
	}
}
class LoanAmount extends BankAccount1 //Sub class
{
	double calculateInterest(double loanAmount,double rate)
	{
		return loanAmount*rate/100; 
	}
}

class HomeLoanAmount extends LoanAmount 
{
	void calculateTotal(double loanAmount,double interest)
	{
		double total=loanAmount+interest;
		
		System.out.println("Loan Amount :"+loanAmount);
		System.out.println("Interest :"+interest);
		System.out.println("Total Amount :"+total);
	}
}

public class MultiLevelInheritanceDemo {

	public static void main(String[] args) {
		HomeLoanAmount obj=new HomeLoanAmount();
		obj.checkBalance();
	    double interest=obj.calculateInterest(100000, 4);
		obj.calculateTotal(100000,interest);

	}

}