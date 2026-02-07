package com.abstraction;

public abstract class Employee {

	public Employee() 
	{
		
	}

	int id=101;
	static String companyName;
	
	void show()
	{
		m1();
	}
	
	static void m1()
	{
		System.out.println("Static method has print ");
	}
	
	abstract int getNumber();
	
	abstract String getName(String name);
	
	abstract void work();
	abstract void login(String userName,String passWord);

}
