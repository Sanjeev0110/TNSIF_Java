package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Doctor //parent class
{
	void consultPatient()
	{
		System.out.println("Doctor checks the patient's temperature and blood pressure");
	}

	void generateBill()
	{
		System.out.println("Basic consultation fee: Rs.500");
	}
}

class Specialist extends Doctor //child class
{
	void consultPatient()
	{
		super.consultPatient();                    // run the parent's version first
		System.out.println("Specialist reviews the scan reports and prescribes treatment");
	}

	void generateBill()
	{
		super.generateBill();                      // parent's Rs.500 fee
		System.out.println("Specialist fee: Rs.1500");
		System.out.println("Total bill: Rs.2000");
	}
}

public class SuperOnMethodDemo1 {

	public static void main(String[] args) {

		System.out.println("===== General Doctor =====");
		Doctor d = new Doctor();
		d.consultPatient();
		d.generateBill();

		System.out.println("===== Specialist =====");
		Specialist s = new Specialist();
		s.consultPatient();
		s.generateBill();
	}

}