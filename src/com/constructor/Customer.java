package com.constructor;

public class Customer 
{
 //constructor Overloading
	
	Customer()
	{
		System.out.println(" O parameterized Constructor");
	}

	Customer(int a)
	{
		System.out.println(" 1 parameterized Constructor");
	}

	Customer(int a,int b)
	{
		System.out.println(" 2 parameterized Constructor");
	}
	public static void main (String args[])
	{
	 new Customer(); //O parameterized Constructor 
	 new Customer(10); // 1 parameterized Constructor
	 new Customer(10,20); // 2 parameterized Constructor
	}
}
