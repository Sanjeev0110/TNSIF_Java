package org.tnsif.cg.c2tc.super_this_instanceofDemo;

	class Bank   //parent class
	{
		void show() {
		System.out.println("This is the Bank");
	}
	
}

class SBI extends Bank{
	void show() {
		super.show();
		System.out.println("This is SBI bank");
		
	}
}


public class SuperOnMethodDemo {
	public static void main(String[] args) {
	
		SBI obj=new SBI();
			obj.show();
		
	}

}
