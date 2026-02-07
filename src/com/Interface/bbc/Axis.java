package com.Interface.bbc;

public class Axis implements Bank
{
	public void pay(double amount)
	{
		System.out.println("Payment Done using Axis Account :"+amount);
	}
}
