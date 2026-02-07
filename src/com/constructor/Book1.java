/*Design a Book class storing title, author, price. Create a copy constructor that copies values from one object to another.*/
package com.constructor;

public class Book1
{
			//Instance Variables
		int bookId;
		String bookName;
		String authorName;
		double bookPrice;
	  Book1(int bookId, String bookName, String authorName, double bookPrice) //Parameterized constructor
	  {
		  this.bookId = bookId;
		  this.bookName=bookName;
		  this.authorName=authorName;
		  this.bookPrice=bookPrice;
		  
	  }
	  Book1(Book1 b)
	  {
		  this.bookId = b. bookId;
		  this.bookName= b.bookName;
		  this.authorName= b.authorName;
		  this.bookPrice= b.bookPrice;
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
		  Book1 b1=new Book1(101,"Java Programmer", "John Doe", 499.99);
		   b1.show();
		   
		  Book1 b2=new Book1(102,"Python Programming", "Jane Smth", 599.99);
		  b2.show();

		  Book1 b3=new Book1(103,"C++ Programming", "Alice johnson", 699.99);
		  b3.show();
		  
		  Book1 b4=new Book1(b1);
		  b4.show();

	  }
	}

