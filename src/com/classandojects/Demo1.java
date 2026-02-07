package com.classandojects;

public class Demo1 
{
	// Instance Variable-Blue
	// Instance Variable have only default value
  int id;
  
  String name;
  
  double marks;
  
  public static void main(String[] args)
  {
	  //Local Variable-Brown
	  Demo1 d=new Demo1();
//	  System.out.println(d); --->// com.classandojects.Demo1@5acf9800 (Address of Object)
	  System.out.println(d.id);  //0
	  System.out.println(d.name);  //null
	  System.out.println(d.marks);  //0.0
  }
}
