package com.inheritance.multilevel;

public class Student extends Human {
	
	int studentId;
	double marks;
	
	Student(String name,int age,String address,int studentId,double marks)
	{
		super(name,age,address);
		this.studentId=studentId;
		this.marks=marks;
	}
	
	void showStudent()
	{
		System.out.println("ID :"+studentId);
		System.out.println("Marks :"+marks);
 	}
}
