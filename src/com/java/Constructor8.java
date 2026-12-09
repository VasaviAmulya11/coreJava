package com.java;

//Constructor chaining 
public class Constructor8 {

	String brand;
	String model;
	String color;
	double price;
	int year;

	{
		System.out.println("Good Morning Have a nice day !!");
	}

	// five arg constructor
	public Constructor8(String brand, String model, String color, double price, int year) {
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;
		this.year = year;
	}

	// four arg constructor
	public Constructor8(String brand, String model, String color, double price) {
		this(brand, model, color, 100000.00, 2026);
	}

	// three constructor
	public Constructor8(String brand, String model, String color) {
		this(brand, model, color, 100000.00);
		System.out.println("Three-arg constructor called ");
	}

	// two arg constructor
	public Constructor8(String brand, String model) {
		this(brand, model, "unknown");
		System.out.println("Two-arg constructor called ");

	}

	// one arg constructor
	Constructor8(String brand) {
		this(brand, "unknown");
		System.out.println("one-arg constructor called ");
	}

	// no-arg constructor
	 Constructor8() {
		this("unknown");
		System.out.println("no-arg constructor called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		Constructor8 b1 = new Constructor8();
		b1.Constructor8Info();

		Constructor8 b2 = new Constructor8("Yamaha");
		b2.Constructor8Info();

		Constructor8 b3 = new Constructor8("Yamaha", "FZ-S");
		b3.Constructor8Info();

		Constructor8 b4 = new Constructor8("Yamaha", "FZ-S", "Green");
		b4.Constructor8Info();

		Constructor8 b5 = new Constructor8("Yamaha", "FZ-S", "Green", 200000.00);
		b5.Constructor8Info();

		Constructor8 b6 = new Constructor8("RE", "Classic", "Black", 300000.00, 2026);
		b6.Constructor8Info();

		System.out.println("main method ended ");
	}

	void Constructor8Info() {
		System.out.println("Brand of the Bike : " + brand);
		System.out.println("Model of the Bike : " + model);
		System.out.println("Color of the Bike : " + color);
		System.out.println("Price of the Bike : " + price);
		System.out.println("Year of the Bike : " + year);
		System.out.println("------------------------------------");
	}

}