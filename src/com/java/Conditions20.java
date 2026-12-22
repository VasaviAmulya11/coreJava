package com.java;

import java.util.Scanner;

//Write a program to check whether a character is a vowel or consonant
public class Conditions20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         System.out.println("enter character:");
         char ch=sc.next().charAt(0);
         if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
        	 System.out.println("vowels");
         }else if (ch >= 'a' && ch <= 'z') {
                 System.out.println("Consonant");
         }else {
        	 System.out.println("invalid input");
         }
       }

}
