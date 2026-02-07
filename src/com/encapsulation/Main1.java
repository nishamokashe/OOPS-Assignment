package com.encapsulation;

public class Main1 {
	public static void main(String args[])
	{
		Person1 p1=new Person1();
		
		p1.setName("Ram");
		p1.setAge(24);
		p1.setCountry("USA");
		
		String name=p1.getName();
		int age=p1.getAge();
		String country=p1.getCountry();
		
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Country:"+country);
		
//		System.out.println("Name:"+p1.getName());
//		System.out.println("Age:"+p1.getAge());
//		System.out.println("Country:"+p1.getCountry());

	}

}
