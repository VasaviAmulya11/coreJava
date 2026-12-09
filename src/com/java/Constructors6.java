package com.java;

//Constructor Overloading 
public class Constructors6{

	String brand;
	String model;
	String color;
	double price;
	int year;

	// Why we should keep same names ..?
	// To avoid naming conventions and provide Better Readability we should use same
	// names.
	// whenever we use same names, to store the value into current class object data
	// members we use this.
	// this is a keyword to invoke current class object data members.
	Constructors6(String brand, String model, String color, double price, int year) {
		System.out.println("all arg constructor ");

		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;
		this.year = year;

	}

	Constructors6(String b) {
		System.out.println("one-arg constructor called !!");
		brand = b;
	}

	Constructors6() {
		System.out.println("no-arg constructor called !!");
		brand = "unknown";
		model = "unknown";
		color = "unknown";
		price = 100000.00;
		year = 2026;
	}

	public static void main(String[] args) {
		System.out.println("main method strated ");

		Constructors6 c = new Constructors6();
		c.Constructors6Info();

		Constructors6 c1 = new Constructors6("KIA");
		c1.Constructors6Info();

		Constructors6 c2 = new Constructors6("Suziki", "Victoris", "White", 2000000.00, 2026);
		c2.Constructors6Info();

		System.out.println("main method ended ");
	}

	void Constructors6Info() {
		System.out.println("Brand of the Car : " + brand);
		System.out.println("Model of the Car : " + model);
		System.out.println("Color of the Car : " + color);
		System.out.println("Price of the Car : " + price);
		System.out.println("Year of the car : " + year);
		System.out.println("**********************************");
	}
}
