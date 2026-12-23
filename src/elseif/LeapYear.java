package elseif;

import java.util.Scanner;

//Check if a given year is a leap year using nested conditions:• Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.
public class LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       System.out.println("enter a year");
       
       int year=sc.nextInt();
       if (year % 4 == 0) {

           if (year % 100 == 0) {

               if (year % 400 == 0) {
                   System.out.println("It is a leap year");
               } else {
                   System.out.println("It is not a leap year");
               }

           } else {
               System.out.println("It is a leap year");
           }

       } else {
           System.out.println("It is not a leap year");
       }

       sc.close();
       
	}

}
