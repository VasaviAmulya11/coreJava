package com.java;

public class Car {
	String brand;
	String model;
	int year;
	public Car(String brand,String model,int year){
		this.brand=brand;
		this.model=model;
		this.year=year;
		//System.out.println("three args called");
	}
	public Car(String brand,String model){
		this(brand,model,2026);
		//System.out.println("two args called");
	}  
	void display() {
		System.out.println("enter brand:"+brand);
		System.out.println("enter model:"+model);
		System.out.println("enter year:"+year);
		System.out.println("-----------------------");
	}

	public static void main(String[] args) {
		Car c1=new Car("Toyota", "Fortuner");
		Car c2=new Car("BMW", "X5", 2025);
         c1.display();
         c2.display();
	}

}
