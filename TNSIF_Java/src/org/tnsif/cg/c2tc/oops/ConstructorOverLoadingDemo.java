package org.tnsif.cg.c2tc.oops;

class EmployeeDetails
{
	int id;
	String name;
	double salary;
	String department;

	// 1. Default constructor: no information
	EmployeeDetails()
	{
		//this(0, "Unknown", 0.0, "Unassigned");
		//System.out.println("Default constructor called");
	}

	// 2. Two parameters: id and name
	EmployeeDetails(int id, String name)
	{
		this(id, name, 15000, "General");
		System.out.println("2-parameter constructor called");
	}

	// 3. Three parameters: id, name, and salary
	EmployeeDetails(int id, String name, double salary)
	{
		this(id, name, salary, "General");
		System.out.println("3-parameter constructor called");
	}

	// 4. Four parameters: full details (the other constructors call this one)
	EmployeeDetails(int id, String name, double salary, String department)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
		System.out.println("4-parameter constructor called");
	}

	
	void display()
	{
		System.out.println("ID         : " + id);
		System.out.println("Name       : " + name);
		System.out.println("Salary     : " + salary);
		System.out.println("Department : " + department);
		System.out.println("-------------------------");
	}
}

public class ConstructorOverLoadingDemo {

	public static void main(String[] args) {

		System.out.println("--- Using the default constructor ---");
		EmployeeDetails e1 = new EmployeeDetails();
		e1.display();

		System.out.println("--- Using id and name ---");
		EmployeeDetails e2 = new EmployeeDetails(101, "Ravi");
		e2.display();

		System.out.println("--- Using id, name, and salary ---");
		EmployeeDetails e3 = new EmployeeDetails(102, "Ananth", 45000);
		e3.display();

		System.out.println("--- Using full details ---");
		EmployeeDetails e4 = new EmployeeDetails(103, "Alex", 80000, "IT");
		e4.display();
	}

}