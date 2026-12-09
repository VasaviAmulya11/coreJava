package com.java;

public class Constructors3 {
     String Name;
     int id;
     String branch;
     int marks;
 
     Constructors3(){
    	 System.out.println("no-args constructors called");
    	 Name="sita";
    	 id=12;
    	 branch="it";
    	 marks=100;	 
     }
     Constructors3(String Name,int id,String branch,int marks){
    	 System.out.println("parameterized method called");
    	 this.Name=Name;
    	 this.id=id;
    	 this.branch=branch;
    	 this.marks=marks;
     }
 
	public static void main(String[] args) {
		Constructors3 a=new Constructors3();
		a.display();
		
		Constructors3 a1=new Constructors3("navya",121,"cse",01);
         a1.display();
	}
        void display() {
		System.out.println("Enter student Name:"+Name);
	   	 System.out.println("Enter student id:"+id);
	   	 System.out.println("Enter student branch:"+branch);
	   	 System.out.println("Enter student marks:"+marks);
		 System.out.println("-------------------------------");
	}

}
