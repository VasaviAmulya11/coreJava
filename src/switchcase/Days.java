package switchcase;

import java.util.Scanner;

public class Days {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       String yn="";
       
       do {
       System.out.println("enter the day:");
       int day=sc.nextInt();
       
       
       switch(day){
       case 1->System.out.println("Monday");
       case 2->System.out.println("tuesday");
       case 3->System.out.println("wednesday");
       case 4->System.out.println("thrusday");
       case 5->System.out.println("friday");
       case 6->System.out.println("saturday");
       case 7->System.out.println("sunday");
       default ->System.out.println("invalid ");
       
       }
       System.out.println("DO YOU WANT TO COUNTINE :CLICK Y FOR YES AND N FOR NO");
       yn=sc.next();
    	   
       }while(yn.equalsIgnoreCase("yes"));
       
	}

}
