//4. Create a Car class with fields brand, model, year. Use constructor overloading to allow:
//   - only brand
//   - brand + model
//   - brand + model + year

package com.constructor;

public class Car 
{
	String brand;
	String model;
	int year;
	
	Car(String brand)
	{
		this(brand,"Unknown", 0);
	}
	
	Car(String brand,String model)
	{
		this(brand,model,0);
	}
	
	Car(String brand,String model,int year)
	{
		this.brand=brand;
		this.model=model;
		this.year=year;
		
		show();
	}

	void show()
	{
		String yearText = (year == 0) ? "N/A" : String.valueOf(year);
		String modelText = (model == "Unknown") ? "Maverick" : String.valueOf(model);

		System.out.println("Brand: " + brand + " ||  Model: " + modelText + " || Year: " + yearText);
		
	}
	
	public static void main(String args[])
	{
		new Car("Ford");
		new Car("Toyota", "Camry");
        new Car("BMW", "M3", 2023);
	}
}
