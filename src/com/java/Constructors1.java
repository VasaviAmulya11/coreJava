package com.java;

public class Constructors1 {
	int id;
	String name;
	//no args constructor
	Constructors1(){
		System.out.println("no-arg constructor called");
	}
	//parameterized constructor
	//this keyword nduku use chestamu anthey manam values assign chesathapu aa values vathaki evvali 
	Constructors1(int id,String name){
		this.id=id;
		this.name=name;
	}
	//instance method
	void employeeinfo() {

		System.out.println("Enter the id:"+id);
		System.out.println("Enter the name:"+name);
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Constructors1 a=new Constructors1();
		a. id=101;//okavela manam values evvakapothey default values print avuthayii
	    a.name="gvyv";
	    a.employeeinfo();//instance method ni call chesa ikkada 

		Constructors1 a1=new Constructors1(102,"mgug");
		a1.employeeinfo();//same instance method ni call chesi print chesa
        System.out.println("main method ended"); 
        
	}

}
