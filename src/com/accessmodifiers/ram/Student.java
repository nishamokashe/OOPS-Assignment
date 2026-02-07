package com.accessmodifiers.ram;

public class Student
{
	private String mobileNumber;
	public String studentName;
	double marks;
	
	public void setMobile(String mob) 
	{
        this.mobileNumber = mob; // 'this' vaprun value save keli
    }
	
	void displayStudentInfo()
	{
		System.out.println("Student name is : "+studentName);
		System.out.println("Student marks is : "+marks);
		System.out.println("Student Mobile No. is : " + mobileNumber); // Private data ithe vapru shakto

	}
	public static void main(String args[])
	{
	  Student s=new Student();
	  s.studentName="Ram";
	  s.marks=90;
	  s.setMobile("31637613661");
	  
	  s.displayStudentInfo();
	  
	  System.out.println(s.studentName);
	  
	  System.out.println(s.mobileNumber);
	  
	}
}
