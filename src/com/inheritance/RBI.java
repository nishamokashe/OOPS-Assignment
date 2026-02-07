package com.inheritance;

public class RBI {
	
	double bankBalance;
	String accountHolderName;
	String ifCode;
	String branchName;
	String accountNumber;
	
	RBI(String accountNumber,double bankBalance,String accountHolderName,String ifCode,String branchName)
	{
		this.bankBalance=bankBalance;
		this.accountHolderName=accountHolderName;
		this.ifCode=ifCode;
		this.branchName=branchName;
		this.accountNumber=accountNumber;
	}
	
	void show()
	{
		System.out.println("Name    :"+accountHolderName);
		System.out.println("AcNO    :"+accountNumber);
		System.out.println("IFSC    :"+ifCode);
		System.out.println("balance :"+bankBalance);
		System.out.println("BranchName :"+branchName);
        System.out.println("--------------------------------------");

	}
	
	void calculateYearlyInterest()
	{
		//4.5 interest 
		System.out.println("Toatal Interst");
	}
	
	void deposit(double amount)
	{
		
		if(amount>0)
		{
			bankBalance +=amount;
		}
		else
		{
			System.out.println("Invalid ammount");
		}
	}
	
	void withdraw()
	{
		
	}

}
