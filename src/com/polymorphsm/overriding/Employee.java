package com.polymorphsm.overriding;

public class Employee
{
	int workingDays;
	 int perDaySalary;
	 double totalSalary;
	 
 void calaculateSalary()
 {
	  workingDays=22;
	  perDaySalary=750;
	 
	  totalSalary=workingDays*perDaySalary;
	 
	 System.out.println("Total Salary of Employee :"+totalSalary);
 }
}
