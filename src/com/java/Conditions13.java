package com.java;

import java.util.Scanner;

//Check whether a number is divisible by neither 3 nor 5
class Conditions13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value");
        int a=sc.nextInt();
        if(a%3!=0 && a%5!=0) {
        	System.out.println("true");
        }else {
        	System.out.println("false");
        }
	}

}
