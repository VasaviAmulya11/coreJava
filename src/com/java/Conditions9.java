package com.java;

import java.util.Scanner;

//11. Check whether a number is a two-digit number.
public class Conditions9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int a=sc.nextInt();
        if((a>=10 && a<=99) || (a>=-99 && a<=-10)){
        	System.out.println("two-digit number");
        }else {
        	System.out.println("not two-digit number");
        }
	}

}
