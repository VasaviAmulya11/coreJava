package com.java;

import java.util.Scanner;


//Check whether a number is divisible by both 3 and 5.
public class Conditions6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the number:");
         int a=sc.nextInt();
         if(a%3==0 && a%5==0 ) {
        	 System.out.println("satisfied");
         }else {
        	 System.out.println("not satisfied");
         }
	}

}
