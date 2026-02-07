package com.Interface.bbc;

public class SBI implements Bank {

	public void pay(double amount)
	{
		System.out.println("Payment Done using SBI Account :"+amount);
	}
}
