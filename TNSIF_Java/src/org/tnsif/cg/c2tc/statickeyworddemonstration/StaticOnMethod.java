package org.tnsif.cg.c2tc.statickeyworddemonstration;

class Calculator
{
	static int add(int a , int b)
	{
		return a+b;
	}
	
	static int square(int n)
	{
		return n*n;
	}
	
	static int multiply(int a,int b)
	{
		return a*b;
				
	}
}

public class StaticOnMethod { 

	public static void main(String[] args) {
		
		System.out.println("sum:"+Calculator.add(6,9));
		System.out.println("square:"+Calculator.square(9));
		System.out.println("Product: " + Calculator.multiply(4, 5));
	}

}

















