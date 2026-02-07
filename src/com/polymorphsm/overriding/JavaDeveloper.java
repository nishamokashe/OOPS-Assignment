package com.polymorphsm.overriding;

public class JavaDeveloper extends Employee
{
	int workingDays;
	 int perDaySalary;
	 double totalSalary;
	 
	 @Override
	void calaculateSalary()
	 {
		  workingDays=22;
		  perDaySalary=1150;
		 
		  totalSalary=workingDays*perDaySalary;

		System.out.println("Total Salary of Java developer :"+totalSalary);
  
	 }
	public static void main(String args[])
	{
		Employee e = new Employee();
		e.calaculateSalary();
		
		JavaDeveloper js=new JavaDeveloper();
		js.calaculateSalary();
	}
}
