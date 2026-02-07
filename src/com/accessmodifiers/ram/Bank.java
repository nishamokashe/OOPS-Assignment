package com.accessmodifiers.ram;

import java.util.Scanner;

public class Bank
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
	  if(enteredPin !=pin)
		 {
		   System.out.println("Wrong PIN ");
		 }
	  else if(amount > balance)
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
  public static void main (String args[])
  {
	  Bank b=new Bank();
	  
	  Scanner sc=new Scanner(System.in);
	  
	  System.out.println("----WelCome Smart Bank System-----");
	  System.out.println("1. Quick Withdraw ");
      System.out.println("2. Secure Withdraw with pin");
      
      System.out.print("Choose option: ");
      int choice=sc.nextInt();
      
      if(choice==1)
      {
    	  System.out.println("Enter the amount for Withdraw :");
    	  double amt=sc.nextDouble();
    	  
    	  b.withdraw(amt);
      }
      else if(choice==2)
      {
    	  System.out.println("Enter Your PIN :");
    	  int pi=sc.nextInt();
    	  
    	  if(pi != 1212) 
    	  { 
              System.out.println("Wrong PIN! Access Denied.");
          } 
          else 
          {
              // PIN barobar asel tarach he execute hoil
              System.out.println("PIN Verified! Enter the amount for Withdraw :");
              double amt = sc.nextDouble();
    	  
    	  
    	  b.withdraw(amt, pi);	 
        }
      }	  
      else
      {
    	  System.out.println("Invalid Choice!:");

      }
		sc.close();
      	  
  }
}
