package org.tnsif.cg.c2tc.wrapperclass;

public class WrapperClassDemo {
    public static void main(String[] args) {

        int quantity = 2;
 
        // Autoboxing
        Integer foodQuantity = quantity;

        System.out.println("Food Quantity: " + foodQuantity);
        System.out.println("Data Type: " + foodQuantity.getClass().getName());

        // Unboxing
        int finalQuantity = foodQuantity;

        
        double price = 150;
        double totalAmount = finalQuantity * price;

        System.out.println("Total Amount: ₹" + totalAmount);
    }
}