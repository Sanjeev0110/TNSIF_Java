package org.tnsif.cg.c2tc.finalkeyworddemonstration;

final class BankSecurity
{
	void verifyPin()
	{
		System.out.println("PIN verified using bank security rules");
	}
}

//class MyBankSecurity extends BankSecurity     // ERROR: cannot inherit from the final class
//{

//}

class BankInfo                                  
{
	void showBank()
	{
		System.out.println("This is a bank");
	}
}

class SBIBranch extends BankInfo                 
{
	void showSBI()
	{
		System.out.println("This is SBI");
	}
}

public class FinalOnClass {

	public static void main(String[] args) {

		BankSecurity security = new BankSecurity();
		security.verifyPin();

		SBIBranch sbi = new SBIBranch();
		sbi.showBank();
		sbi.showSBI();
	}

}