package com.polymorphism.overloading;

public class Payment
{
 
	void pay(String upiID, double amount)
	{
		System.out.println("  ** Payment Details (PhonePay) **");
		System.out.println("sUPI ID :"+upiID);
		System.out.println("Amount Paid :"+amount);
		System.out.println("====================================");

		
	}
	
	void pay(long cardNumber,String expiry,double amount)
	{
		System.out.println("  ** Payment Details (Cardit Card) **");
		System.out.println("Card Number: "+cardNumber);
		System.out.println("Expiry Date: "+expiry);
		System.out.println("Amount Paid : "+amount);
		System.out.println("====================================");

	}
	
	void pay(long cardNumber,int pin,double amount)
	{
		System.out.println("  ** Payment Details (Debit Card) **");
		System.out.println("Card Number: "+cardNumber);
		System.out.println("Transaction PIN: ****"); // Security sathi pin hide kela
		System.out.println("Amount Paid : "+amount);
		System.out.println("====================================");

	}
	
	public static void main(String args[])
	{
		Payment p=new Payment();
		
		p.pay("abc@xyz", 500);
		
		p.pay(3872983793L, "12/29", 1000);
		
		p.pay(9819412837L, 1212, 1500);
	}
	
}
