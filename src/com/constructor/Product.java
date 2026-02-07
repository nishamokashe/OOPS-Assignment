package com.constructor;

public class Product
{
	int productId;
	String productName;
	double productPrice;
	int productQuantity;
	
	//Parameterized constructor
	Product(int productId,String productName,double productPrice,int productQuantity) 
	{
		this.productId=productId;
		this.productName=productName;
		this.productPrice=productPrice;
		this.productQuantity=productQuantity;
		
		 
	}
	
	//Copy Constructor // parameterized constructor which accepts object of same class
	Product(Product p)
	{
		this.productId=p.productId;
		this.productName=p.productName;
		this.productPrice=p.productPrice;
		this.productQuantity=p.productQuantity;
	}
	
	void show()
	{
		System.out.println("Product ID :"+productId);
		System.out.println("Product Name :"+productName);
		System.out.println("Product Price :"+productPrice);
		System.out.println("Product Quantty :"+productQuantity);
		
		System.out.println("=====================================");
	}
  public static void main(String args[])
  {
	  //Copy one object into another object using copy constructor
	  
	  Product p1=new Product(101,"Laptop",75000.00,5);
	  // I want to copy first product
	  p1.show();
	  
	  Product p2=new Product(102,"Smart Phone",25000.00,10);
	  p2.show();
	  
	  Product p3=new Product(103,"Tablet",15000.00,7);
	  p3.show();
	  
	  Product p4=new Product(p1);
	  p4.show();
  }
}
