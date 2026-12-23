package elseif;
/*1. Calculate the total electricity bill based on units consumed:
• First 50 units: ₹0.50/unit
• Next 100 units (51–150): ₹0.75/unit
• Next 100 units (151–250): ₹1.20/unit
• Above 250 units: ₹1.50/unit*/

import java.util.Scanner;

public class Electricitybill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the units:");
		int units=sc.nextInt();
		double price;
		if(units<=50) {
			price=(0.5*units);
			System.out.println("enter price:"+price);
		}else if(units>=51 && units<=100) {
			price=(0.75*units);
			System.out.println("enter price:"+price);
		}else if( units>=151 && units<=250) {
			price=(1.20*units);
			System.out.println("enter price:"+price);
		}else if(units>=250) {
			price=(1.50*units);
			System.out.println("enter price:"+price);
		}else {
			System.out.println("invalid units");
		}
		

	}

}
