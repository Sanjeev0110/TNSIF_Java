package org.tnsif.cg.c2tc.oops;

 class Employee{
	
	private String name;
	private int id;
	private double salary;
	
	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}
 }


	public class UsingEncapsulation {
	
	public static void main(String[] args) {
		Employee emp = new Employee();
		emp.setName("Alex");
		emp.setId(101);
		emp.setSalary(100000);
		
		System.out.println("--------------Employee Details-------------");
		System.out.println("Employee Name:"+emp.getName());
		System.out.println("Employee Id:"+emp.getId());
		System.out.println("Employee Salary:"+emp.getSalary());
		

	}

	}
