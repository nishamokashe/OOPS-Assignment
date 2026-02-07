package com.Interface;

//public class Demo extends Test ==> we cannot extend interface using class
public class Demo implements Test
{
	public void login()
	{
		System.out.println("Login");
	}
	public void register()
	{
		System.out.println("Register");

	}
	public static void main(String args[])
	   {
//		   Test.id=111; //Error-The final field Test.id cannot be assigned
		                /*A final variable can not be changed once it is assigned*/
//		   Test t= new Test (); //Cannot instantiate the type Test -->We can not create the object of the class
	        Demo d=new Demo();
	        d.login();
	        d.register();
	        
	        d.m2();
	     // d.m3(); //private can not access outside the class
	        
	        System.out.println(Test.id);
	        System.out.println(Test.age);

	        Test.m1(); /*define static methods in interfaces that can be called independently without an object. 
	                     These methods are not inherited.*/
	  
	   
	   }
}
