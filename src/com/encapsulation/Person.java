package com.encapsulation;

public class Person {
	
	private String name;
	
	public String getName()
	{
		return name;
	}
	
	public void setName(String name)
	{
		if(name.equals("Nisha"))
		{
		 this.name=name;
		} else
		{
		  this.name="Name is Not Match";
		}
	}

}
