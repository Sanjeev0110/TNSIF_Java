package org.tnsif.cg.c2tc.javabasics;

import java.util.Scanner;

public class Fibonacci
{
	
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the term for Fibonacci Series:");
	int n = sc.nextInt();
	
	long a=0;
	long b=1;
	for (int i=0;i<n;i++)
	{
		System.out.println(a+"");
		long next = a+b;
		a=b;
		b=next;
	}
}
}

	