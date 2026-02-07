package com.inheritance;

public class InstaUser extends User {
	int id=22;
	
	void bankBalance()
	{
		System.out.println("Bank Balance is 300000");
	}
	void show()
	{
		System.out.println(id); //own
		System.out.println(super.id); //parent
		
		bankBalance(); //own
		super.bankBalance(); //parent
	}
	
//	static void m3()
//	{
//		super.bankBalance(); //ERROR : non-static method //Cannot use super in a static context
//	}

	public static void main(String args[])
	{
	  InstaUser i = new InstaUser();
	  i.show();
	}
}
