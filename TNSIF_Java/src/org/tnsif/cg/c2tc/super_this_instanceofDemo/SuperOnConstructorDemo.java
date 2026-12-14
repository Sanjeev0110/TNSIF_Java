package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class PatientDetails //parent class
{
	int patientId;
	String name;
	int age;

	PatientDetails(int patientId, String name, int age)
	{
		this.patientId = patientId;
		this.name = name;
		this.age = age;
		System.out.println("PatientDetails constructor called");
	}
}



class InsuredPatientDetails extends PatientDetails //child class
{
	String policyNumber;
	double coverageAmount;

	InsuredPatientDetails(int patientId, String name, int age, String policyNumber, double coverageAmount)
	{
		super(patientId, name, age);
		this.policyNumber = policyNumber;
		this.coverageAmount = coverageAmount;
		System.out.println("InsuredPatientDetails constructor called");
	}

	void showDetails()
	{
		System.out.println("Patient ID : " + patientId);
		System.out.println("Name       : " + name);
		System.out.println("Age        : " + age);
		System.out.println("Policy No  : " + policyNumber);
		System.out.println("Coverage   : " + coverageAmount);
	}
}

public class SuperOnConstructorDemo {

	public static void main(String[] args) {

		InsuredPatientDetails p = new InsuredPatientDetails(101, "Ravi", 35, "POL-7788", 200000);
		p.showDetails();
	}

}