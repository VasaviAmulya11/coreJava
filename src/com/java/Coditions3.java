package com.java;

import java.util.Scanner;

public class Coditions3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the telugu marks:");
         int telugu=sc.nextInt();
         System.out.println("enter the hindi marks:");
         int hindi=sc.nextInt();
         System.out.println("enter the english marks:");
         int english=sc.nextInt();
         System.out.println("enter the math marks:");
         int math=sc.nextInt();
         
         if(telugu>35 && hindi>35 && english>35 && math>35) {
        	 System.out.println("pass");
         }else {
        	 System.out.println("fail");
         }
         double result=telugu+hindi+english+math/4.0;
         System.out.println("the average marks:"+result);
	}

}
