package com.java;

import java.util.Scanner;

//Write a program to check whether a year is a leap year or not.
public class Conditions18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the year:");
        int year=sc.nextInt();
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
        	System.out.println("leap year");
        }else {
        	System.out.println("not a leap year");
        }
	}

}
