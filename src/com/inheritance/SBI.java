package com.inheritance;

public class SBI extends RBI {
	
	SBI(String accountNumber,double bankBalance,String accountHolderName,String ifCode,String branchName)
	{
		super(accountNumber,bankBalance,accountHolderName,ifCode,branchName);
	}
public static void main(String args[])
{
	SBI sbi=new SBI("3880434255",20000.00,"Aadi","SBI001234","Tambri Vibhag,Dharashiva");
	sbi.calculateYearlyInterest();
	sbi.deposit(3000);
	sbi.withdraw();
	sbi.show();
	
	System.out.print("==================================================");
	SBI sbi1=new SBI("4767489833",30000.00,"Ram","SBI001234","Tambri Vibhag,Dharashiva");
	sbi1.calculateYearlyInterest();
	sbi1.deposit(2000);
	sbi1.withdraw();
	sbi1.show();
	
	System.out.print("==================================================");

	SBI sbi3=new SBI("9874712878",40000.00,"Shyam","SBI001234","Tambri Vibhag,Dharashiva");
	sbi3.calculateYearlyInterest();
	sbi3.deposit(1000);
	sbi3.withdraw();
	sbi3.show();
}
}
