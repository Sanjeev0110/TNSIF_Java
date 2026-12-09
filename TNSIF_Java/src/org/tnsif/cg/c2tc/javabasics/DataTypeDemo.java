package org.tnsif.cg.c2tc.javabasics;

// Food delivery
public class DataTypeDemo {

	public static void main(String[] args) {

		// Primitive data types
		int orderId = 101;
		double price = 299.99;
		boolean isDelivered = false;
		char grade = 'A';
		float deliveryDistance = 5.3f;
		long deliveryBoyMobile = 9876534545L;
		byte deliveryTime = 45;
		short restaurantId = 12;

		// Non-primitive data types
		String customerName = "Anjali";
		String[] foodItems = { "Burger", "Fries", "Coke" };

		System.out.println("========== Order Summary ==========");
		System.out.println("Customer Name       : " + customerName);
		System.out.println("Order ID            : " + orderId);
		System.out.println("Restaurant ID       : " + restaurantId);
		System.out.println("Delivery Boy Contact: " + deliveryBoyMobile);
		System.out.println("Food Items          :");
		for (String item : foodItems) {
			System.out.println("   - " + item);
		}
		System.out.println("Total Price         : Rs." + price);
		System.out.println("Delivery Distance   : " + deliveryDistance + " km");
		System.out.println("Expected Time       : " + deliveryTime + " minutes");
		System.out.println("Delivered           : " + isDelivered);
		System.out.println("Restaurant Grade    : " + grade);
	}

}