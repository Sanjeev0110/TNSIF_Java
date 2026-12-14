package org.tnsif.cg.c2tc.oops;

class Calculator
{
	// Different number of parameters
	int add(int a, int b)
	{
		return a + b;
	}

	int add(int a, int b, int c)
	{
		return a + b + c;
	}

	// Different data type of parameters
	double add(double a, double b)
	{
		return a + b;
	}

	// Different order of parameter types
	void show(String name, int id)
	{
		System.out.println("Name: " + name + ", ID: " + id);
	}

	void show(int id, String name)
	{
		System.out.println("ID: " + id + ", Name: " + name);
	}
}

class BillPrinter
{
	double calculateBill(double price)
	{
		return price;
	}

	double calculateBill(double price, int quantity)
	{
		return price * quantity;
	}

	double calculateBill(double price, int quantity, double discountPercent)
	{
		double total = price * quantity;
		return total - (total * discountPercent / 100);
	}
}

public class MethodOverloadingDemo {

	public static void main(String[] args) {

		Calculator calc = new Calculator();

		System.out.println("add(10, 20)        : " + calc.add(10, 20));
		System.out.println("add(10, 20, 30)    : " + calc.add(10, 20, 30));
		System.out.println("add(2.5, 3.5)      : " + calc.add(2.5, 3.5));

		calc.show("Ravi", 101);
		calc.show(102, "Priya");

		System.out.println("-------------------------------");

		BillPrinter bill = new BillPrinter();

		System.out.println("One item            : Rs." + bill.calculateBill(120));
		System.out.println("3 items             : Rs." + bill.calculateBill(120, 3));
		System.out.println("3 items, 10% off    : Rs." + bill.calculateBill(120, 3, 10));
	}

}