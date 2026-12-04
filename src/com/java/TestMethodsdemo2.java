package com.java;



//no return type && with parameters
public class TestMethodsdemo2 {

	public static void main(String[] args) {
		TestMethodsdemo2 a=new TestMethodsdemo2();
		System.out.println("math problems");
		Addition(10,40,50);
        subscration(30,40);
        multipulaction(7,4);
        division(10,20,30);
        percantage(70,100);
        a.addsub(4,6,8);
        a.emp(2, 5.6f, 8, 1,6);
        System.out.println("completed");
	}
	static void percantage(double a,double b) {
		System.out.println("percantage method called");
		System.out.println("percantage of two numbers:"+(a%b));
	}
	static void division(float a,float b,float c) {
		System.out.println("division method called");
		System.out.println("division of three numbers:"+(a/b/c));
	}
	static void subscration(int a, int b) {
		System.out.println("subscration method called");
		System.out.println("subscration of two numbers:"+(a-b));
	}
	void emp(int f,float x,int c, int s,double u) {
		System.out.println("all the values are printing");
		System.out.println("all the values are printing:"+(f+x-c*u/s));
	}
	static void Addition(int a,int b,int c) {
		System.out.println("Addition method called");
		System.out.println("Addition of three numbers :"+(a+b+c));
	}
	static void multipulaction(float a, float b) {
		System.out.println("multipulation method called");
		System.out.println("multipulation of two numbers: "+a*b);
	}
	 void addsub(int a,int b,int c) {
		 System.out.println("both add and sub");
		 System.out.println("add and sub:"+((a+b)-c));
	 }
	 

}
