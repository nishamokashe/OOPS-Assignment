package com.encapsulation;

public class Test
{
  public static void main(String args[])
  {
	  User us=new User();
	  
	  us.setPassword("3434");
	  us.setUserName("Aadi");
	  
	  System.out.println(us.getUserName());
  }
}
