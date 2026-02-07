package com.encapsulation;

public class MainEmployee
{
  public static void main(String args[])
  {
	  Employee e=new Employee();
	  
	  e.setId(23);
	  e.setName("Aad");
	  e.setSalary(60000.00);
	  
	  System.out.println("Employee Id :"+e.getId());
	  System.out.println("Employee Name :"+e.getName());
	  System.out.println("Employee Salary :"+e.getSalary());


  }
}
