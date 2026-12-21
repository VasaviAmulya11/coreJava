package com.java;

import java.util.Scanner;

//Check whether a number is NOT divisible by 5
public class Conditions12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("enter the number:");
           int a=sc.nextInt();
           if(a%5!=0) {
        	   System.out.println("true");
           }
           System.out.println("ended");
	}

}
