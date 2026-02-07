package com.constructor;

public class User 
{
 User() //Non Parameterized constructor--->The constructor which does not accepts any parameters s called as parameterize constructor 
 {
	 System.out.println("Constructer called ");
 }
 
 User(int a) //Parameterized constructor-->The constructor which accepts parameters s called as parameterize constructor 
 {
	 System.out.println("Constructer called ");
 }
 
 void m1()
 {
	 System.out.println("m1 method call");
 }
 
 public static void main(String args[])
 {
	 User u=new User();
	 u.m1();
 }
}
