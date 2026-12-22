package com.java;

import java.util.Scanner;

//Check whether a number is positive, negative, or zero.
public class Conditions14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the value");
         int a=sc.nextInt();
         if(a>0) {
        	 System.out.println("positive");
         }else {
        	 System.out.println("negative");
         }
         if(a==0) {
        	 System.out.println("zero");
         }else
        	 System.out.println("not zero");
         }

	}



//if(a > 0) {
//System.out.println("positive");
//} else if(a < 0) {
//System.out.println("negative");
//} else {
//System.out.println("zero");
//}
