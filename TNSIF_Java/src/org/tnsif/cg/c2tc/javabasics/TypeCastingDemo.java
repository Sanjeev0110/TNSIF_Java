package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {

public static void main(String[] args) {
		
		//Implicit casting
		
		//shopping cart
		
		int quantity=3;
		double pricePerItem=99.50;
		double totalPrice=quantity*pricePerItem; //int->double automatically

		//Explicit casting
		
		double discount=10.75;
		int ronundedDiscount= (int)discount;//explicit 
		 
		double finalAmount= totalPrice-ronundedDiscount;
		
		System.out.println("Online Shopping Summary");	
		System.out.println("Items Bought: "+quantity);
		System.out.println("Price per item: "+pricePerItem);
		System.out.println("Total price: "+totalPrice);
		System.out.println("Discount: "+discount);
		System.out.println("Rounded discount: "+ronundedDiscount);
		System.out.println("Final Amount: "+finalAmount);
	}

}