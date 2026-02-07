package com.polymorphism.overloading;

public class Payment1
{
	void pay(String upiID, double amount)
	{
		System.out.println("  ** Payment Details (PhonePay) **");
		
		if(amount>0)
		{
			System.out.println("Payment of ₹" + amount + " successful via PhonePay (" + upiID + ")");
		}
		else
		{
			System.out.println("Error: Invalid amount for PhonePay!");
		}
		System.out.println("====================================");

		
	}
	
	void pay(long cardNumber,String expiry,double amount)
	{
		System.out.println("  ** Payment Details (Cardit Card) **");
		
		if(amount>0 && String.valueOf(cardNumber).length() >= 12)
		{
			System.out.println("Payment of ₹" + amount + " successful via Credit Card.");
		}
		else
		{
			System.out.println("Error: Credit Card details or Amount is invalid!");
		}
		System.out.println("====================================");

	}
	
	void pay(long cardNumber,int pin,double amount)
	{
		System.out.println("  ** Payment Details (Debit Card) **");
		
		if(amount>0 && pin > 999 && pin < 10000)
		{
			System.out.println("Payment of ₹" + amount + " successful via Debit Card.");
		}
		else
		{
			System.out.println("Error: Wrong PIN or Invalid Amount!");
		}
		System.out.println("====================================");

	}
	
	public static void main(String args[])
	{
		Payment1 p1 =new Payment1();
		
		p1.pay("abc@UPI", 500);
		
		p1.pay(3872983793534L, "12/29", 1000);
		
		p1.pay(981941283752L, 121, 1500);
		
//		p1.pay(1234567890L, 0, -50);  // Fail (Invalid amount ani PIN)
	}
		

}
