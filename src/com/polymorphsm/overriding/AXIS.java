package com.polymorphsm.overriding;

public class AXIS extends Bank
{
	long principal;  //Mudgal (suruvatici rakkam)

	double interest;  //Vyajacha dar (percentage madhe)

	int time;  // Kalavadhi (varshat)
	
	void calaculateInterest()
	{
		principal=400000L;
		interest=6.5;
		time=1;
		
		// Rate of Interest Calculation
        double rate = (interest * 100) / (principal * time);

        System.out.println("The Rate of Interest in AXIS class ");

        System.out.println("The Rate of Interest is: " + rate + "%");
	}
	public static void main(String args[])
	{
		Bank b=new Bank();
		b.calaculateInterest();
		
		System.out.println("===========================================");
		
		SBI s=new SBI();
		s.calaculateInterest();

		System.out.println("===========================================");

		AXIS a=new AXIS();
		a.calaculateInterest();

		System.out.println("===========================================");

		
	}
	 
}
