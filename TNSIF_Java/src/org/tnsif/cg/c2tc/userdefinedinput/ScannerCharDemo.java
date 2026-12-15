package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerCharDemo {

	public static void main(String[] args) {
		   
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the character:");
		  
		char ch = sc.next().charAt(0);
	
		System.out.println("you Enetered:"  +ch);
		sc.close();
	}

}
