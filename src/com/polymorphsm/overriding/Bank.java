package com.polymorphsm.overriding;

public class Bank 
{
	long principal;  //Mudgal (suruvatici rakkam)

	double interest;  //Vyajacha dar (percentage madhe)

	int time;  // Kalavadhi (varshat)
	
	void calaculateInterest()
	{
		principal=100000L;
		interest=4.5;
		time=2;
		
		// Rate of Interest Calculation
        double rate = (interest * 100) / (principal * time);

        System.out.println("The Rate of Interest in Bank class");

        System.out.println("The Rate of Interest is: " + rate + "%");
	}
}
