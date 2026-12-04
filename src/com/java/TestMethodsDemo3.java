package com.java;

import java.util.Scanner;
public class TestMethodsDemo3 {

	public static void main(String[] args) {
		TestMethodsDemo3 g1=new TestMethodsDemo3();
		 
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		System.out.println("Enter your First name : ");
		sc.nextLine();
		String fn = sc.nextLine();
		System.out.println("Enter your last name : ");
		String ln = sc.next();

		System.out.println("Enter your Height : ");
		float height = sc.nextFloat();

		System.out.println("Enter your weight :");
		double weight = sc.nextDouble();

		System.out.println("Enter your Gender ");
		char gen = sc.next().charAt(0);
	   g1.genderInfo(gen);
		g1.getFullName(fn, ln);
		g1.getAge(age);
		g1.heightAndWeightInfo(height, weight);
        sc.close();
		System.out.println("main method ended ");

	}

	void genderInfo(char c) {
		System.out.println("Gender details : " + c);
	}

	void heightAndWeightInfo(float h, double w) {
		System.out.println("My Height is : " + h);
		System.out.println("My Weight is : " + w);
	}

	void getAge(int age) {
		System.out.println("My Age is : " + age);
	}

	void getFullName(String fname, String lname) {
		String fullname = fname + " " + lname;
		System.out.println("MY Full name is: " + fullname);
	}

}
