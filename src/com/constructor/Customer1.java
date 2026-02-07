package com.constructor;

public class Customer1 
{
	// Constructor Overloading
	//To Achieve Constructor Chaining in java
	Customer1()
	{
		this(10); //calling 1 parameterized constructor
		System.out.println(" 0 parameterized Constructor");
	}

	Customer1(int a)
	{
		this(10,20); //calling 2 parameterized constructor
		System.out.println(" 1 parameterized Constructor");
	}

	Customer1(int a,int b)
	{
		System.out.println(" 2 parameterized Constructor");
	}
	public static void main (String args[])
	{
	 new Customer1(); //O parameterized Constructor 
	
	}
}
