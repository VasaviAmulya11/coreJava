package com.java;

import java.util.Scanner;

public class Conditions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value:");
		int n=sc.nextInt();
		if(n>0) {
			System.out.println("positive");
		}else {
			System.out.println("negative");
		}
	}

}
