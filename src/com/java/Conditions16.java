package com.java;

import java.util.Scanner;

//Write a program to print grades based on student marks (A, B, C, D, Fail)
public class Conditions16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("enter marks:");
           double marks=sc.nextDouble();
           if(marks>0 || marks<100) {
        	   System.out.println("Invalid marks");
           }
           else if(marks>=90) {
        	   System.out.println("A grade");
           }else if(marks>=80) {
        	   System.out.println("B grade");
           }else if(marks>=70) {
        	   System.out.println("C grade");
           }else if(marks>=60) {
        	   System.out.println("D grade");
           }else {
        	   System.out.println("fail");
           }
	}

}
