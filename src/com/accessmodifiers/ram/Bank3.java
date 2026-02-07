package com.accessmodifiers.ram;

import java.util.Scanner;

public class Bank3
{
	private double balance=5000;
	  private int pin=1212;
	  
	// He method 'true'  jar PIN barobar asel tar, nahi tar 'false'
	    public boolean validatePin(int enteredPin) {
	        return this.pin == enteredPin;
	    }
	  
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
		  if (!validatePin(enteredPin)) 
		  {
	            System.out.println("Wrong PIN ");
	        } 
		   else if (amount > balance) 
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
		  Bank3 b=new Bank3();
		  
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
	            
	    	  if (b.validatePin(pi) == false) 
	    	    { 
	                System.out.println("Wrong PIN! Access Denied.");
	            } 
	    	  else
	    	  {
	                System.out.print("PIN Verified! Enter amount: ");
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
