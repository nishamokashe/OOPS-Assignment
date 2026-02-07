package com.inheritance;

public class Student1 
{
  
  Student1(int id, String name, String address)
  {
	  this.studentId=id;
	  this.studentName=name;
	  this.address=address;
	  
  }
	int studentId;
	
	String studentName;
	
	String address;
  
  void show()
  {
	  System.out.println("Student Id :"+studentId);
	  System.out.println("Student Name :"+studentName);
	  System.out.println("Address :"+address);
  }
  
  void study()
  {
	 System.out.println("Student is studying");
  }
	 
  void attendClass()
  {
	 System.out.println("Student is attendng class");
  }
}
