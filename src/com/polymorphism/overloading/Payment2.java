package com.polymorphism.overloading;

import java.util.Scanner;

public class Payment2 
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
		Scanner scanner=new Scanner(System.in);
		
		Payment2 p2 =new Payment2();
		
		System.out.println("--- Payment System ---");
        System.out.println("1. PhonePay");
        System.out.println("2. Debit Card");
        
        System.out.print("Choose option: ");
		
		int choice=scanner.nextInt();
		
		if(choice==1)
		{
			System.out.println("Enter UPI ID :");
			String id =scanner.next();
			
			System.out.println("Enter Amount :");
			double amt=scanner.nextDouble();	
			
			p2.pay(id, amt); // method overloading call
		}
		else if(choice==2)
		{
			System.out.println("Enter Card Number :");
			long card=scanner.nextLong();
			
			System.out.println("Enter Pin :");
			int pin=scanner.nextInt();
			
			System.out.println("Enter Amount :");
			double amt=scanner.nextDouble();
			
			p2.pay(card, pin, amt);
		}
		else {
            System.out.println("Invalid Choice!");
        }

        scanner.close(); // Scanner band karne nehami changle aste
		
	}
		

}

	