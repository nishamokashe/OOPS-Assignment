package com.constructor;

public class BankAccount 
{
	//Attribute(Instance Variable)
 long accountNumber;
 String holderName;
 double balance;
 
 //1.Default Constructor
 BankAccount()
 {
	this.accountNumber=1234151211;
	this.holderName="New Customer";
	this.balance=0.0;
	
 }
 
 //2.Parameterized constructor
 BankAccount(long accountNumber, String holderName, double balance)
 {
	 this.accountNumber=accountNumber;
	 this.holderName=holderName;
	 this.balance=balance;
 }
 
 //Method to display account details
 void show()
 {
	 System.out.println("Account :"+accountNumber);
	 System.out.println("Holder :"+holderName);
	 System.out.println("Balance :"+balance);
	 System.out.println("---------------------------------");
 }
 public static void main(String args[])
 {
	// 1. Initializing using the Default Constructor
     // This will use the "Unknown" and "0.0" values defined in your class
	 BankAccount a1=new BankAccount();
	// Displaying the results
     System.out.println("--- Account 1 Details ---");
     a1.show();
	 
	 // 2. Initializing using the Parameterized Constructor
     // This sends specific data directly to the object
     BankAccount a2 = new BankAccount(980654321, "John Doe", 55000.00);
     BankAccount a3 = new BankAccount(987684693, "riya joy", 80000.75);
 	// Displaying the results
     System.out.println("--- Account 2 Details ---");
     a2.show();
     a3.show();
 }
}
