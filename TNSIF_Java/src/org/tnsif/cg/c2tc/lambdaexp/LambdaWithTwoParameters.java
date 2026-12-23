package org.tnsif.cg.c2tc.lambdaexp;

interface BonusCalculator2
{
	double calculate(double salary, double percent);
}

public class LambdaWithTwoParameters {

	public static void main(String[] args) {

		double salary = 50000;
		double percent = 10;

		BonusCalculator2 bonus = (s, p) -> s * p / 100;            // two parameters: salary and percent

		double bonusAmount = bonus.calculate(salary, percent);
		double totalSalary = salary + bonusAmount;

		System.out.println("Salary       : " + salary);
		System.out.println("Bonus (" + percent + "%) : " + bonusAmount);
		System.out.println("Total salary : " + totalSalary);

		System.out.println("-------------------------");

	
	}

}

