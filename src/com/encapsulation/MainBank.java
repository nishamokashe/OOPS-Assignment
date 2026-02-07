package com.encapsulation;

public class MainBank
{
 public static void main(String args[])
 {
	 BankAccount ba=new BankAccount();
	 
	 ba.setAccountNumber("SB-3714780");
	 ba.setBalance(6000);
	 
	 System.out.println("AccountNumber : "+ba.getAccountNumber());
	 System.out.println("Balance is: "+ba.getBalance());

 }
}
