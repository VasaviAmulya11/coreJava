package com.java;

public class PriceOfMobile {

	public static void main(String[] args) {
		int mobileprice=15000;
		long Bankbalance=50000000000L;
		float gst=(mobileprice*18.5f)/100;
		System.out.println("gts amount:"+gst);
		
		double discount=12.5;
		double gstd=(mobileprice*discount)/100;
        System.out.println("the gstd is"+" :"+gstd);
        double finalprice=mobileprice-discount;
        double finalprice1=finalprice+gst;
        System.out.println("enter finalprice"+":"+finalprice);
        System.out.println("enter mobileprice"+":"+mobileprice);
        System.out.println("entr Bankbalance"+":"+Bankbalance);
        
        
        
	}

}
