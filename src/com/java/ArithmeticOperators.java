package com.java;
import java.util.Scanner;

public class ArithmeticOperators {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the english marks:");
		int english=sc.nextInt();
		System.out.println("enter the social marks:");
		int social=sc.nextInt();
		System.out.println("enter the science marks:");
		int science=sc.nextInt();
		int total=english+social+science;
		System.out.println("enter total marks:"+total);
		double d=total/3;
		System.out.println("enter the average marks:"+d);

	}

}
