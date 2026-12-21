
//Check whether a character is a lowercase letter.
package com.java;

import java.util.Scanner;

//Check whether a character is an uppercase letter.
public class Conditions8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Scanner sc=new Scanner(System.in);
           System.out.println("enter the character:");
           char ch=sc.next().charAt(0);
           if(ch>='a'&& ch<='s') {
        	   System.out.println("yes uppercase");
           }else {
        	   System.out.println("not uppercase");
           }
           
	}

}