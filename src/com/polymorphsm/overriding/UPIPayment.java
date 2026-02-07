package com.polymorphsm.overriding;

public class UPIPayment extends PaymentProcess 
{
    @Override
    void processTransaction(double amount)
    {
        System.out.println("Processing UPI Payment... Linking to Bank Server.");
        System.out.println("Payment of ₹" + amount + " successful via UPI!");
    }

}
