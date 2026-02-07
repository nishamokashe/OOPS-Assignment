package com.polymorphism.overloading;

public class User1
{

	void show(int id,String userName)
	  {
		  System.out.println("ID :"+id);
		  System.out.println("UserName :"+userName);

	  }
	  void show(int id, String userName,String password,String email)
	  {
		  System.out.println("ID :"+id);
		  System.out.println("UserName :"+userName);
		  System.out.println("Password :"+password);
		  System.out.println("Email :"+email);

		  
	  }
	  void show(int id, String userName,String password,String email,String address,String mobileNo)
	  {
		  System.out.println("ID :"+id);
		  System.out.println("UserName :"+userName);
		  System.out.println("Password :"+password);
		  System.out.println("Email :"+email);
		  System.out.println("Address :"+address);
		  System.out.println("Mobile No. :"+mobileNo);

	  }
	  
	  public static void mian(String[] args)
	  {
		  User1 user1=new User1();
//		  user.show(101, "Aadi");
		  
		  user1.show(101, "Aad", "1212", "AadiByJava@gmail.com");
		  
		  System.out.println("===================================");
		  
		  user1.show(101, "Aad", "1212", "AadiByJava@gmail.com","Pune","9312473133");
		  
	  }
}
