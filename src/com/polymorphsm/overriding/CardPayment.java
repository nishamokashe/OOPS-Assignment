package com.polymorphsm.overriding;

public class CardPayment extends PaymentProcess 
{
    @Override
    void processTransaction(double amount) 
    {
        System.out.println("Processing Card Payment... Validating CVV.");
        System.out.println("Payment of ₹" + amount + " successful via Credit/Debit Card!");
    }
    
    public static void main (String args[])
    {
//    	PaymentProcess ps=new PaymentProcess();
//    	
//    	ps.processTransaction(1000.00);
    	
    	UPIPayment up = new UPIPayment();
    	up.processTransaction(5000);
    	
    	System.out.println("=================================");
    	
    	CardPayment cp = new CardPayment();
    	cp.processTransaction(3000);
    }
 
    
}
