package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerClassDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);         

		System.out.print("Enter your name: ");
		String name = sc.nextLine();                 

		System.out.print("Enter your age: ");
		int age = sc.nextInt();                       

		System.out.println("-------------------------");
		System.out.println("Name: " + name + ", Age: " + age);
		sc.close();                              
	}

}