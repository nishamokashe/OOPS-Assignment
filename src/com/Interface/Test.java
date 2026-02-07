package com.Interface;

// Demo of all related points on interface
public interface Test 
{
   int id=101; //Interface contain variable by default public static final
   
   public static final int age=23;
   
//   Test() //Interfaces cannot have constructors
//   {
//	   
//   }
   
   void login(); // Interface contain method by default public abstract.
   
   public abstract void register();
   
 
   //Java 8 feature
   //static method
   
   static void m1()
   {
	   System.out.println("Static Method call");
	   
   }
   
   //default
   
   default void m2()
   {
	   m3();
	   System.out.println("default Method call");
   }
   
   private void m3()
   {
	  System.out.println("private Method call");  
   }
   
}
