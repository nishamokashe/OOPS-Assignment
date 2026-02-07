package com.abstraction;

public class Student extends Employee
{
	int getNumber()
	{
		return 100;
	}
	
	String getName(String name)
	{
	  return name;	
	}
	
	void show()
	{
		System.out.println("Name is : "+getName("Ram"));

	}
	
	void work()
	{
		System.out.println("Working Employee ");
	}
	
	void login(String userName,String passWord)
	{
		System.out.println("USer Name :"+userName);
		System.out.println("PassWord : "+passWord);

	}
	
	public static void main(String args[])
	{
//		Employee e=new Employee();
		
		Student s2=new Student();
		s2.show();
		
		s2.work();
		s2.login("aadi", "1212");
		
	}
}
