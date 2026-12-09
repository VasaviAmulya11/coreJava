package com.java;

public class Constructors7 {
        String bikename;
        String model;
        int price;
        int year;
        
         Constructors7(String bikename, String model, int price, int year) {
        	// display();
			this.bikename = bikename;
			this.model = model;
			this.price = price;
			this.year = year;
		}
		 Constructors7(String bikename, String model, int price) {
			this.bikename = bikename;
			this.model = model;
			this.price = price;
		}
		 Constructors7(String bikename, String model) {
			this.bikename = bikename;
			this.model = model;
		}
		 Constructors7(String bikename) {
			this.bikename = bikename;
			
		}
		Constructors7(){
     
        }
		 void display() {
			 System.out.println("Enter bike name:"+bikename);
			 System.out.println("Enter bike model:"+model);
			 System.out.println("Enter bike price:"+price);
			 System.out.println("Enter year:"+year);
			 System.out.println("------------------------");
		 }
	public static void main(String[] args) {
		Constructors7 a=new Constructors7();
		a.display();
		Constructors7 a1=new Constructors7("Royal Enfield","Classic 350",180000,2024);
         a1.display();
         Constructors7 a2=new Constructors7("Royal Enfield","Classic 350",180000);
         a2.display();
         Constructors7 a3=new Constructors7("Royal Enfield","Classic 350");
         a3.display();
         Constructors7 a4=new Constructors7("Royal Enfield");
         a4.display();
	}

}
