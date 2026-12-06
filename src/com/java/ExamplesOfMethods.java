package com.java;



// return type && return parameters
public class ExamplesOfMethods {

	public static void main(String[] args) {
		System.out.println("basic mathematical operations");
		ExamplesOfMethods e=new ExamplesOfMethods();
		Squareofnumbers(76,20);
		cubeofnumbers(5,3,8);
		averageofnumbers(6,9);
		largestnumbers(9,6);
		smallestnumbers(5,7);
		simpleintrest(10f,24f,50f);
	    areaofcircle(5);
	    areaofrectangle(10,5);
	    e.emp();
	    e.student();
	    games();
	    food();
	   e.marks(90,100);
		System.out.println("basic mathematical operations Ended");
	}
   static void Squareofnumbers(int a, int b) {
	   System.out.println("Square of two numbers:"+(a*b));
   }
   static void cubeofnumbers(int a,int b,int c) {
	   System.out.println("cubeofnumbers:"+(a*b*c));
   }
   static void averageofnumbers(float a,float b) {
	   System.out.println("Average of numbers:"+(a+b)/6);
   }
   static void largestnumbers(int a,int b) {
	   System.out.println("largestnumbers:"+(a>b));
   }
   static void smallestnumbers(int a,int b) {
	   System.out.println("smallestnumbers:"+(a<b));
   }
   static void simpleintrest(float a, float b,float c) {
	   System.out.println("simpleintrest:"+(a*b*c)/100);
   }
   static void areaofcircle(float radius) {
	   double area=Math.PI* radius*radius;   
	   System.out.println("areaofcircle:"+area);
   }
   static void areaofrectangle(float length ,float breadth) {   
	   System.out.println("areaofcircle:"+length*breadth);
   }
   // no return type && no parameters
    void emp() {
    	System.out.println("all the employees are came");
    }
    void student() {
    	System.out.println("all the student present in the ground");
    }
    // with return type && no parameters
    static void games() {
    	System.out.println("who are having interest in games please give the name to cr");
    }
    static void food() {
    	System.out.println("the food order was delivered");
    }
    //no return type && with parameters
    void marks(int a,int b) {
    	System.out.println("how got the high marks:"+(a<b));
    }
}

