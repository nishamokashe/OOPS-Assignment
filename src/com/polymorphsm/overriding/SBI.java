package com.polymorphsm.overriding;

public class SBI extends Bank
{
	long principal;  //Mudgal (suruvatici rakkam)

	double interest;  //Vyajacha dar (percentage madhe)

	int time;  // Kalavadhi (varshat)
	
	
	void calaculateInterest()
	{
		principal=10000L;
		interest=7.5;
		time=4;
		
		// Rate of Interest Calculation
        double rate = (interest * 100) / (principal * time);

        System.out.println("The Rate of Interest in SBI class ");

        System.out.println("The Rate of Interest is: " + rate + "%");
	}
}
