package com.Interface.bbc;

public class App {
	
	public static void main(String args[])
	{
//		SBI sbi=new SBI();
//		sbi.pay(111);
//		
//		HDFC hd=new HDFC();
//		hd.pay(222);
//		
//		Axis axs=new Axis();
//		axs.pay(333);
		
		// ** UpCasting ** 
		
//		Bank bank;  //interface refereance
		
//		bank=new SBI();
//		bank.pay(111);
		
		// OR
		
		// UpCasting in java
		Bank sbi=new SBI();
		sbi.pay(111);
		
		Bank hdfc=new HDFC();
		hdfc.pay(222);
		
		Bank axis=new Axis();
		axis.pay(333);
		
		
	}

}
