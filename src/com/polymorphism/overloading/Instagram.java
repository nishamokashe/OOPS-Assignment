package com.polymorphism.overloading;

import java.util.Scanner;

public class Instagram
{
  // Login Using OTp
	void login()
	{
		int otp=(int)(Math.random()*10000);
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter you OTP :"+otp);
		
		int userOtp=sc.nextInt();
		
		if(userOtp == otp)
		{
			System.out.println("Login Success");
		}
		else
		{
			System.out.println("Login Failed");
		}
	}
   	
	//Login Using userName and password
	void login(String username,String password)
	{
		if(username.equals("Ram")&& password.equals("1212"))
		{
			System.out.println("Login Success");
		}
		else
		{
			System.out.println("Login Failed");
		}
	}
	
	public static void main(String args[])
	{
		Instagram i=new Instagram();
//		i.login();
		i.login("Ram","1212");
	}
}
