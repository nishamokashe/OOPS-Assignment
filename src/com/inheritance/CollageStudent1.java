package com.inheritance;

public class CollageStudent1 extends Student1 
{
	
 public CollageStudent1(int id, String name, String address) {
		super(id,name,address); //calling parent class constructor
		System.out.println("CollageStudent Constructor Called");
	}

 public static void main(String args[])
 {
	 CollageStudent1 cs = new CollageStudent1(101,"Aadi","Pune");
	 cs.show();
 }
}
