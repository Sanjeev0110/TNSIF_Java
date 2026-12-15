package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerAllTheMethodsDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Name:");
		System.out.println("hasNextLine():    " + sc.hasNextLine());
		String name = sc.nextLine();
		 
		System.out.print("Enter roll number: ");
		System.out.println("hasNextInt()     : " + sc.hasNextInt());
		int rollNo = sc.nextInt();
	
		System.out.print("Enter age: ");
		System.out.println("hasNextByte()    : " + sc.hasNextByte());
		byte age = sc.nextByte();

		System.out.print("Enter admission year: ");
		System.out.println("hasNextShort()   : " + sc.hasNextShort());
		short year = sc.nextShort();

		System.out.print("Enter phone number: ");
		System.out.println("hasNextLong()    : " + sc.hasNextLong());
		long phone = sc.nextLong();

		System.out.print("Enter CGPA: ");
		System.out.println("hasNextFloat()   : " + sc.hasNextFloat());
		float cgpa = sc.nextFloat();

		System.out.print("Enter percentage: ");
		System.out.println("hasNextDouble()  : " + sc.hasNextDouble());
		double percentage = sc.nextDouble();

		System.out.print("Staying in hostel? (true/false): ");
		System.out.println("hasNextBoolean() : " + sc.hasNextBoolean());
		boolean hostel = sc.nextBoolean();

		System.out.print("Enter grade (A/B/C): ");
		System.out.println("hasNext()        : " + sc.hasNext());
		char grade = sc.next().charAt(0);

		System.out.println("===== Student Details =====");
		System.out.println("Name           : " + name);
		System.out.println("Roll No        : " + rollNo);
		System.out.println("Age            : " + age);
		System.out.println("Admission Year : " + year);
		System.out.println("Phone          : " + phone);
		System.out.println("CGPA           : " + cgpa);
		System.out.println("Percentage     : " + percentage);
		System.out.println("Hostel         : " + hostel);
		System.out.println("Grade          : " + grade);

		sc.close();
		
		
	}

}
