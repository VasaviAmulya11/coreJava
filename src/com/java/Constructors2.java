package com.java;

public class Constructors2 {
	String collegename;
	int collegeid;
	String branch;
	int rollno;
	// parameterized constructors  
	Constructors2(String collegename,int collegeid,String branch,int rollno){
		System.out.println("parameterized constructor called");
	this.collegename=collegename;
	this.collegeid=collegeid;
	this.branch=branch;
	this.rollno=rollno;
		
	}
	Constructors2(){
		System.out.println("no-args constructors called");
		collegename="unknown";
		collegeid=121;
		branch="it";
		rollno=1227;
	}
	

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Constructors2 a1=new Constructors2();
		a1.collegeinfo();
		Constructors2 a=new Constructors2("vmtw",121,"it",1227);
	
		a.collegeinfo();
		
		System.out.println("main method ended");
		

	}
	void collegeinfo() {
		System.out.println("enter the collegename:"+collegename);
		System.out.println("enter the collegeid:"+collegeid);
		System.out.println("enter the branch:"+branch);
		System.out.println("enter the rollno:"+rollno);
		System.out.println("----------------------------------");
		
		
	}

}
