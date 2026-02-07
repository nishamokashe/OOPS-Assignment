package com.constructor;

public class Student 
{
	int rollNo;
	String name;
	int marks;
	
 Student(int rollNo, String name, int marks)
 {
	 this.rollNo=rollNo;
	 this.name=name;
	 this.marks=marks;
	 
	 show();
 }
 
 void show()
 {
	 System.out.println("Strudent Roll No. :"+rollNo);
	 System.out.println("Strudent Name :"+name);
	 System.out.println("Strudent Marks :"+marks);
	 
	 System.out.println("=======================");
 }
 public static void main(String args[])
 {
	 Student s=new Student(101,"Shita",88);
	 Student s1=new Student(102,"Rita",60);
	 Student s2=new Student(103,"Gita",87);
 }
}
