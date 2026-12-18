package com.java;
import java.util.Scanner;

public class Operators {
static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter the first value:");
		int a=sc.nextInt();
		System.out.println("Enter the second value:");
		int b=sc.nextInt();
		
		System.out.println("Enter the before swapping a the values:"+a);
		System.out.println("Enter the before swapping b the values:"+b);
		System.out.println("----------------------------------------------");
		//XOR condition ani swap kosam use chestamu
		a=a^b;
		b=a^b;
		a=a^b;
		
		System.out.println("Enter the after swapping a the values:"+a);
		System.out.println("Enter the after swapping b the values:"+b);

	}

}
