package com.java;

public class Constructors4 {
	String Brand;
	String model;
	int price;
	int ram;
	Constructors4(){
		Brand="oneplue";
		model="nvinv";
		price=20000;
		ram=8;
	}
	Constructors4(String Brand,String model,int price,int ram){
		this.Brand=Brand;
		this.model=model;
		this.price=price;
		this.ram=ram;
		
	}
	void display() {
		System.out.println("Enter mobile Brand:"+Brand);
		System.out.println("Enter mobile model:"+model);
		System.out.println("Enter mobile price:"+price);
		System.out.println("Enter mobile ram:"+ram);
		System.out.println("---------------------------");
	}

	public static void main(String[] args) {
		Constructors4 a=new Constructors4();
		a.display();
		Constructors4 a1=new Constructors4("opp","c22",40000,8);
         a1.display();
	}

}
