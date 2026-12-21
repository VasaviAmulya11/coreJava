package com.java;

import java.util.Scanner;

//Check whether a number is divisible by 3 AND 5 OR 7.
public class Conitions11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("enter the value:");
           int a=sc.nextInt();
       if(((a%3==0) && (a%5==0 ) )|| (a%7==0)) {
    	   System.out.println("true");
       }
       System.out.println("ended");
	}
	
}
	
