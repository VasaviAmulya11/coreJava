package com.java;

import java.util.Scanner;

//Write a program to find the biggest among three numbers
public class Conditions17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          Scanner sc=new Scanner(System.in);
          System.out.println("enter the number:");
          int a=sc.nextInt();
          System.out.println("enter the number:");
          int b=sc.nextInt();
          System.out.println("enter the number:");
          int c=sc.nextInt();
          if(a>b && a>c) {
        	  System.out.println("a is biggest");
          }else if(b>a && b>c) {
        	  System.out.println("b is biggest");
          }else if(c>a && c>b) {
        	  System.out.println("c is biggest");
          }else {
        	  System.out.println("two numbers are equalS");
          }
	}

}
