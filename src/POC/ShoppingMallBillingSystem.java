package POC;

//Shopping Mall Billing System

import java.util.Scanner;

public class ShoppingMallBillingSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("welcome to KLM");
		System.out.println("Enter customer name:");
		String customerName = sc.next();
		System.out.println("enter mobile number:");
		long mobileNumber = sc.nextLong();
		String invoiceNo = "KLM001";
		String yn = "";
		double Total_bill = 0;

		do {
			System.out.println("choose a category:");
			String category = sc.next();

			switch (category) {
             case "western" -> {
				String wyn = "";
				double western_bill = 0;
				do {
					System.out.println("enter western items:");
					String items = sc.next();

					switch (items) {

					case "tops" -> {
						double topprice = 400;
						System.out.println("enter top price:" + topprice);
						western_bill = western_bill + topprice;
					}
					case "jeans" -> {
						double jeansprice = 899;
						System.out.println("enter ieans price:" + jeansprice);
						western_bill = western_bill + jeansprice;
					}

					case "t-shirt" -> {
						double t_shirtprice = 350;
						System.out.println("enter t-shirt price:" + t_shirtprice);
						western_bill = western_bill + t_shirtprice;
					}

					case "jacket" -> {
						double jacketprice = 350;
						System.out.println("enter jacket price:" + jacketprice);
						western_bill = western_bill + jacketprice;
					}

					case "skirt" -> {
						double Skirtprice = 350;
						System.out.println("enter Skirt price:" + Skirtprice);
						western_bill = western_bill + Skirtprice;
					}
					default -> System.out.println("item is unavilable");
					}
					System.out.println("Do you want to continue the western items: cilck y for yes and n for no");
					wyn = sc.next();
				} while (wyn.equalsIgnoreCase("y"));
				Total_bill = Total_bill + western_bill;
				System.out.println("enter total bill for western :" + western_bill);
				System.out.println("----------------------------------------------");
				System.out.println("Do you want to continue the another categorys:click y for yes and n for no");
				yn = sc.next();

			} // case western close

			case "traditional" -> {
				String tyn = "";

				double traditional_bill = 0;
				do {
					System.out.println("enter tradition items:");
					String items = sc.next();

					switch (items) {

					case "saree" -> {
						double sareeprice = 2500;
						System.out.println("enter the saree price:" + sareeprice);
						traditional_bill = traditional_bill + sareeprice;
					}
					case "kurti" -> {
						double kurtiprice = 800;
						System.out.println("enter the saree price:" + kurtiprice);
						traditional_bill = traditional_bill + kurtiprice;
					}
					case "lehenga" -> {
						double lehengaprice = 3500;
						System.out.println("enter the lehenga price:" + lehengaprice);
						traditional_bill = traditional_bill + lehengaprice;
					}
					case "anarkali" -> {
						double anarkaliprice = 2000;
						System.out.println("enter the anarkali price:" + anarkaliprice);
						traditional_bill = traditional_bill + anarkaliprice;
					}
					default -> System.out.println("item is unavilable");
					}

					System.out.println("Do you want to continue the western items: cilck y for yes and n for no");
					tyn = sc.next();

				} while (tyn.equalsIgnoreCase("y"));
				Total_bill = Total_bill + traditional_bill;
				System.out.println("enter total bill for traditional :" + traditional_bill);
				System.out.println("----------------------------------------------");
				System.out.println("Do you want to continue the another categorys:click y for yes and n for no");
				yn = sc.next();
			}
			case "footwear" -> {
				String fyn = "";
				double footwearbill = 0;
				do {
					System.out.println("enter footwear item:");
					String items = sc.next();

					switch (items) {

					case "sneakers" -> {
						double sneakersprice = 1500;
						System.out.println("enter the sneakers price:" + sneakersprice);
						footwearbill = footwearbill + sneakersprice;
					}
					case "sandals" -> {
						double sandalsprice = 600;
						System.out.println("enter the sandals price:" + sandalsprice);
						footwearbill = footwearbill + sandalsprice;
					}
					case "flats" -> {
						double flatsprice = 500;
						System.out.println("enter the flats price:" + flatsprice);
						footwearbill = footwearbill + flatsprice;
					}
					case "boots" -> {
						double bootsprice = 2000;
						System.out.println("enter the boots price:" + bootsprice);
						footwearbill = footwearbill + bootsprice;
					}
					default -> System.out.println("item is unavilable");
					}

					System.out.println("Do you want to continue the footwear items: cilck y for yes and n for no");
					fyn = sc.next();

				} while (fyn.equalsIgnoreCase("y"));
				Total_bill = Total_bill + footwearbill;
				System.out.println("enter total bill for footwear :" + footwearbill);
				System.out.println("----------------------------------------------");
				System.out.println("Do you want to continue the another categorys:click y for yes and n for no");
				yn = sc.next();

			}

			}// switch close
		} while (yn.equalsIgnoreCase("y"));

		double discount = (Total_bill * 10) / 100;
		double afterdiscount = Total_bill - discount;
		double gst = (afterdiscount * 5) / 100;
		double finalBill = afterdiscount + gst;

		System.out.println("================================");
		System.out.println("       KLM SHOPPING MALL");
		System.out.println("================================");

		System.out.println("Invoice Number: " + invoiceNo);
		System.out.println("Customer Name: " + customerName);
		System.out.println("Mobile Number: " + mobileNumber);

		System.out.println("--------------------------------");
		System.out.println("Total Bill: " + Total_bill);
		System.out.println("Discount (10%): " + discount);
		System.out.println("After Discount: " + afterdiscount);
		System.out.println("GST (5%): " + gst);
		System.out.println("--------------------------------");
		System.out.println("Final Bill: " + finalBill);
		System.out.println("================================");
		System.out.println("Thank you for shopping!");

	}
}
