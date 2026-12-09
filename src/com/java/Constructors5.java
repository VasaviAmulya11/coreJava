package com.java;

public class Constructors5 {
	String Brand;
	String model;
	int price;
	int ram;
	Constructors5(){
		Brand="oneplue";
		model="nvinv";
		price=20000;
		ram=8;
	}
	Constructors5(String Brand,String model,int price,int ram){
		this.Brand=Brand;
		this.model=model;
		this.price=price;
		this.ram=ram;
		
	}
	Constructors5(String Brand,int price){
		this.Brand=Brand;
		this.price=price;
	}
	void display() {
		System.out.println("Enter mobile Brand:"+Brand);
		System.out.println("Enter mobile model:"+model);
		System.out.println("Enter mobile price:"+price);
		System.out.println("Enter mobile ram:"+ram);
		System.out.println("---------------------------");
	}

	public static void main(String[] args) {
		Constructors5 a=new Constructors5();
		a.display();
		Constructors5 a1=new Constructors5("opp","c22",40000,8);
         a1.display();
         Constructors5 a2=new Constructors5("poco",40000);
         a2.display();
	}

}

