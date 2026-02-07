package com.constructor;

public class Book 
{
	//Instance Variables
	int bookId;
	String bookName;
	String authorName;
	double bookPrice;
  Book(int bookId, String bookName, String authorName, double bookPrice) //Parameterized constructor
  {
	  this.bookId = bookId;
	  this.bookName=bookName;
	  this.authorName=authorName;
	  this.bookPrice=bookPrice;
	  
	  show();
  }
  
  void show()
  {
	  System.out.println("Book Id: "+bookId);
	  System.out.println("Book Name: "+bookName);
	  System.out.println("Book Author: "+authorName);
	  System.out.println("Book Price: "+bookPrice);
	  
	  System.out.println("-------------------------------");
  }
  
  public static void main(String args[])
  {
	  // Anonymous Object
	  // The Object which don't have any name is called Anonymous object.
	   new Book(101,"Java Programmer", "John Doe", 499.99);
	   
	  new Book(102,"Python Programming", "Jane Smth", 599.99);

	  new Book(103,"C++ Programming", "Alice johnson", 699.99);

  }
}
