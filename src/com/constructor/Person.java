/*Create a Person class with a private variable age. Initialize age through a constructor. 
   Add validation in constructor: if age < 0, set age = 0. Print age.*/
package com.constructor;

public class Person
{
  private int age;
  
  Person(int age)
  {
	  if(age<0)
	  {
		  this.age=0;
		  System.out.println("Age cannot be negative.");
	  }
	  else
	  {
		  this.age=age;
	  }
  }
  void printAge()
  {
	  System.out.println("Person's Age: " +age);
	  System.out.println("-----------------");
  }
  
  public static void main(String args[])
  {
	  Person p=new Person(22);
	  p.printAge();
	  
	  Person p1=new Person(-10);
	  p1.printAge();
	  
  }
}
