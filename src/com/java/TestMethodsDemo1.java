package com.java;
import java.util.Scanner;
//no return type && no parameters
public class TestMethodsDemo1 {
	//static String s = "vmtw";

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter student details  ");
		System.out.println("enter college name:");
		sc.next();
		System.out.println("enter dept name:");
		sc.next();
		System.out.println("enter rollno:");
		sc.next();
		System.out.println("enter section name :");
		sc.next();
		System.out.println("enter fees:");
		sc.next();
		System.out.println("hod name:");
		sc.next();
	System.out.println("details ended");
		TestMethodsDemo1 d=new TestMethodsDemo1();
          collegeName();
          dept();
          rollno();
          section();
          fees();
          d.hod();
	}
	public static void collegeName() {
		//System.out.println("enter college name:");
		
	}
	public static void dept() {
		//System.out.println("enter dept name:");
	}
      public static void rollno() {
    	 // System.out.println("enter rollno:");
      }
      public static void section() {
    	  //System.out.println("enter section name :");
      }
      public static void fees() {
    	  //System.out.println("enter fees:");
      }
      void hod() {
    	  //System.out.println("hod name:");
      }
}
