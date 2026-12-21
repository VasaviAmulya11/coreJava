package com.java;
//Check whether a person's age is greater than 18.

import java.util.Scanner;

public class Conditions5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.println("enter age:");
      int age=sc.nextInt();
      if(age>=18) {
    	  System.out.println("your eligible for voting");
      }else {
    	  System.out.println("not eligible for voting");
      }
	}

}
