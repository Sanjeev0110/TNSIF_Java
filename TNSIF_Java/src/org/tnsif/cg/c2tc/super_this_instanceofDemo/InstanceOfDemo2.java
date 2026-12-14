package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class PaymentMethod
{
	void makePayment()
	{
		System.out.println("Processing payment");
	}
}
class CreditCard extends PaymentMethod
{
	void swipeCard()
	{
		System.out.println("Swiping the card");
	}
}
class Paypal extends PaymentMethod
{
	void loginToPaypal()
	{
		System.out.println("Logging into paypal");
	}
}
public class InstanceOfDemo2 {

	public static void main(String[] args) {
		PaymentMethod payment=new PaymentMethod();
		
		payment=new CreditCard();
		
		if(payment instanceof CreditCard)
		{
			CreditCard cc=(CreditCard)payment;
			cc.swipeCard();
		}
		else if(payment instanceof Paypal)
		{
			Paypal pp=(Paypal)payment;
			pp.loginToPaypal();
			
	}
		
	}

}