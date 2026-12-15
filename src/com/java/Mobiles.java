package com.java;
//copy args constructors
public class Mobiles {
	String brandName;
	String model;
	int price;
	int ram;
Mobiles(String brandName,String model,int price,int ram){
	this.brandName=brandName;
	this.model=model;
	this.price=price;
	this.ram=ram;  
}
Mobiles(Mobiles b){
    this.brandName=b.brandName;
	this.model=b.model;
	this.price=b.price;
	this.ram=b.ram; 
}

	public static void main(String[] args) {
		Mobiles a=new Mobiles("onepluse","ce2lite",20000,8);
		Mobiles b=new Mobiles(a);
		System.out.println(a.brandName+" "+a.model+" "+a.price+" "+a.ram);
		System.out.println(b.brandName+" "+b.model+" "+b .price+" "+b.ram);
	}

}
