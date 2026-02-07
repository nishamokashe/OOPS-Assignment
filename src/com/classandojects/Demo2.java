package com.classandojects;

public class Demo2 {
	int id;
	String name;
	double salary;
	
//	void set()
//	{
//		System.out.println("Set Method");
//	}
//	
//	void set(int i, String s, double d) //parameter local Variable
	void set(int id, String name, double salary) //parameter local Variable
	{
//		id=i;
//		name=s;
//		salary=d;

		// this s used to refer instance variable of class
		// this we can use in the case where local variable name  and instance variable are same.
		this.id=id;
		this.name=name;
		this.salary=salary;
//		show();
		
	}
	
	void show()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}
	
	public static void main(String[] args)
	{
		Demo2 d1 = new Demo2(); //constructor
//		d1.set();
		d1.set(45,"Ram",60000.00); //argument
		d1.show();
		
		System.out.println("====================");
		Demo2 d2 = new Demo2();
		d2.set(46,"Shyam",30000.00);
		d1.show();
		
//		System.out.println(d1.id);
//		System.out.println(d1.name);
//		System.out.println(d1.salary);
	}

}
