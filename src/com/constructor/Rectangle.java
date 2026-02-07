//3. Write a Rectangle class that calculates area using values given through a constructor. Test with different objects.

package com.constructor;

public class Rectangle 
{
  double length,width;
  
  Rectangle(double length, double width)  //Parameterized constructor
  {
	  this.length=length;
	  this.width=width;
	  
	  display();
  }
  
  double area() 
  {
	  return length*width;
  }
  
  void display()
  {
	  System.out.println("Rrectangle :"+length+" x "+width);
	  System.out.println("Area Of Rectangle is : "+area());
	  System.out.println("------------------------");
  }
  public static void main(String args[])
  {
	  new Rectangle(5.10,5.5); //Instance creation or object creation
	  new Rectangle(15.5,11.0);
	  new Rectangle(12.2,8.0);


  }
  
}
