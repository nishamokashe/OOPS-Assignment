package com.inheritance.multilevel;

public class Human {

	String name;
	int age;
	String address;
	
	public Human(String name, int age, String address) {
		super();  // call parent class constructor 
		this.name = name;
		this.age = age;
		this.address = address;
	}

	void showHumanData()
	{
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Address :"+address);

	}

}
