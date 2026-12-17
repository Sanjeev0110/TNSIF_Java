package org.tnsif.cg.c2tc.markerinterface;

public class MarkerInterfaceDemo {

	public static void main(String[] args) {
		Registration s1=new Student(101,"Neha",12000,"Python");
		Registration s2=new Student(102,"Hema",30000,"Java");
		
		if(s1 instanceof Registration) {
			System.out.println("Student is Registred");
		}
		else
		{
			System.out.println("Student is not Registered");
		}

	}

}