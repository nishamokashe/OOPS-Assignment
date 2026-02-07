package com.polymorphism.overloading;

public class Student 
{

//	//No of parameter can be different

	void study(int i)
	{
		System.out.println("Student s doing study Using Moble");
	}
	void study(int i,int j)
	{
		System.out.println("Student s doing study Using Laptop");
	}
	
	void study()
	{
		System.out.println("Student s doing study Using NoteBook");
	
	}
	
	public static void main(String args[])
	{
		Student s = new Student();
		s.study();
		s.study();
		s.study();
	}
	

	//Type of parameter can be different
	
//	void study(int i)
//	{
//		
//	}
//	
//	void study(float j)
//	{
//		
//	}
//	
//	void study(long k)
//	{
//		
//	}
	
	// Sequence can be different
	
//	void study(int i,String s)
//	{
//		
//	}
//	
//	void study(String s,int i)
//	{
//		
//	}
//	

}
