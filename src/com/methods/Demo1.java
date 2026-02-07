package com.methods;

public class Demo1 
{
//	// Method Without parameter and without return type (void not return value)
//	void add()
//	{
//		System.out.println("add Method");
//	}
	
//	// Method With parameter and without return type
//	void show(String name,int age)
//	{
//		System.out.println("Name : "+name);
//		System.out.println("Age : "+age);
//	}
	
//	// 3.with return type and Without parameter  
//		String getNumber()
//		{
//			int x=100;
//			String s="Aadi";
//			return s.toUpperCase();
//			System.out.println("hello"); //Unreachable code / return statement is last statement
//		}
	
	// 4)with return type and With parameter
	String getName(String name)
	{
		return name+"AndJava";
	}
   public static void main(String[] args)
   {
	 Demo1 d = new Demo1();
	 String x=d.getName("Aadi");
	 System.out.println(x);
	 
//	 String s=d.getNumber();
//	 System.out.println(s);
	 
//	 d.show("Aadi",25);
//	 d.add();
//	 d.add();
//	 d.add();
   }
}
