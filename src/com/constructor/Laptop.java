/*Make a Laptop class where the default constructor sets price to 50000 and a parameterized constructor changes 
  that price. Display laptop price for objects created using both.*/

package com.constructor;

public class Laptop 
{
	double price;
 Laptop()
 {
	 this(50000);
 }
 Laptop(double price)
 {
	 this.price=price;
	 
	 show();
 }
 
 void show()
 {
	 System.out.println("Price of Laptop is :"+price);
 }
 public static void main(String args[])
 {
	 new Laptop();
	 
	 new Laptop(25000);
 }
}
