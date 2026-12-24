package elseif;

import java.util.Scanner;

public class Poc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("welcome to resturant");
		String yn = "";

		double total_bill = 0;
		do {
			System.out.println("choose category:");
			String category = sc.next();

		switch (category) {
		
		case "veg" -> {
			String vyn = "";
			double vegTotalbill = 0;
			do {
				System.out.println("enter veg items:");
				String items = sc.next();

				switch (items) {

				case "pb" -> {
					double pbprice = 400;
					System.out.println("enter panner biryani price :" + pbprice);
					vegTotalbill = vegTotalbill + pbprice;
				}
				case "cb" -> {
					double cbprice = 500;
					System.out.println("Enter the item cashew biryani:" + cbprice);
					vegTotalbill = vegTotalbill + cbprice;
				}
				case "svb" -> {
					double svbprice = 350;
					System.out.println("enter the item special vegbiryani:" + svbprice);
					vegTotalbill = vegTotalbill + svbprice;
				}
				case "pbmb" -> {
					double pbmbprice = 600;
					System.out.println("enter the item panner butter masala biryani:" + pbmbprice);
					vegTotalbill = vegTotalbill + pbmbprice;
				}
				default -> System.out.println("enter the item is unavilable");
				}

				System.out.println("Do you want to continue the veg items:click y for yes and n for no");
				yn = sc.next();

			} while (yn.equalsIgnoreCase("y"));
			total_bill = total_bill + vegTotalbill;
			System.out.println("enter total veg bill:" + total_bill);
			System.out.println("-----------------------------------------------------");
             System.out.println("Do you want to continue another category item:Click y for yes and n for no");
             yn=sc.next();
		}

		case "nonveg" -> {
			String nvyn = "";
			double nonvegTotalbill = 0;
			do {

				System.out.println("enter non veg items:");
				String items = sc.next();

				switch (items) {
				case "cb" -> {
					double cbprice = 400;
					System.out.println("enter chicken biryani :" + cbprice);
					nonvegTotalbill = nonvegTotalbill + cbprice;
				}
				case "mb" -> {
					double mbprice = 500;
					System.out.println("enter mutton biryani :" + mbprice);
					nonvegTotalbill = nonvegTotalbill + mbprice;
				}
				case "fb" -> {
					double fbprice = 600;
					System.out.println("enter fish biryani :" + fbprice);
					nonvegTotalbill = nonvegTotalbill + fbprice;

				}
				case "cdb" -> {
					double cdbprice = 600;
					System.out.println("enter chicken dum biryani :" + cdbprice);
					nonvegTotalbill = nonvegTotalbill + cdbprice;

				}
				default -> System.out.println("items is unavilable");

				}
				System.out.println("Do you want to continue the non veg items:click y for yes and n for no");
				yn = sc.next();
				
			} while (yn.equalsIgnoreCase("y"));
			total_bill = total_bill + nonvegTotalbill;
			System.out.println("enter total non veg bill:" + nonvegTotalbill);
			System.out.println("-----------------------------------------------------");
			System.out.println("Do you want to continue another category item:Click y for yes and n for no");
            yn=sc.next();
		}
          
		}
		}while(yn.equalsIgnoreCase("y"));
		
		
		double gst=(total_bill*5)/100;
		double finalbill=total_bill+gst;
		
		System.out.println("Your total bill is:"+total_bill);
		System.out.println("GST amount:"+gst);
		System.out.println("enter final bill:"+finalbill);
	}
}
