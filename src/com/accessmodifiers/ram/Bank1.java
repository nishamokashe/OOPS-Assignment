package com.accessmodifiers.ram;

public class Bank1 
{
	private double balance=5000;
	  private int pin=1212;
	  
	  void withdraw(double amount)
	  {
		 if(amount > balance)
		 {
			 System.out.println("Insufficient Balance");
		 }
		 else
		 {
             balance=balance-amount;
			 System.out.println("Payment of ₹ "+ amount + " Withdraw successfuly");
			 System.out.println("Total Reamaing Balance is" +balance);
		 }
	  }
	  
	  void withdraw(double amount, int enteredPin)
	  {
		 if(amount > balance)
		 {
			 System.out.println("Insufficient Balance");
		 }
		 else if(enteredPin !=pin)
			 {
			   System.out.println("Wrong PIN ");
			 }
		 else
		 {
			 balance=balance-amount;
			 System.out.println("Payment of ₹ "+ amount + " Withdraw successfuly");
			 System.out.println("Total Reamaing Balance is" +balance);
		 }
		}
	  
	  public static void main (String args[])
	  {
		  Bank1 b=new Bank1();
		  
		  b.withdraw(500);
		  System.out.println("=================================");

		  b.withdraw(1000, 9999);
		  
		  System.out.println("=================================");
		  b.withdraw(3000, 1212);
	  }
}
