package org.tnsif.cg.c2tc.javabasics;

public class VariableDemo {
	 int price=490; //instance vari
	 
	 void print()
	 {
		 String msg="Thank you for shopping"; //local var
		 System.out.println("Message");
	 }
	
	static String message="Welcome to Capgemini coding center"; //static var
	

	public static void main(String[] args) {
		VariableDemo obj=new VariableDemo();    
		System.out.println(obj.price);
		obj.print();
		System.out.println(message);

	}

}
