package org.tnsif.cg.c2tc.lambdaexp;

interface BonusCalculator
{
	double calculate(double salary);
}

public class LambdaWithOneparameter {

	public static void main(String[] args) {

		double salary = 50000;
		

		BonusCalculator bonus = s -> s * 10 / 100;          //lambdaexp       // 10% bonus

		double bonusAmount = bonus.calculate(salary);
		double totalSalary = salary + bonusAmount;

		System.out.println("Salary       : " + salary);
		System.out.println("Bonus (10%)  : " + bonusAmount);
		System.out.println("Total salary : " + totalSalary);
	}

}



