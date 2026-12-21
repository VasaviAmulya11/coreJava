package com.java;

import java.util.Scanner;

//Check whether a character is an uppercase letter.
public class Conditions7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("enter the character:");
           char ch=sc.next().charAt(0);
           if(ch>='A'&& ch<='Z') {
        	   System.out.println("yes uppercase");
           }else {
        	   System.out.println("not uppercase");
           }
           
	}

}
