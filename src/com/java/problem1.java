package com.java;

 public class problem1 {
  String EmployeeName;
  int salary;
  String companyName;
  problem1(String EmployeeName,int salary,String companyName){
	  this.EmployeeName=EmployeeName;
	  this.salary=salary;
	  this.companyName=companyName;
  }

	public static void main(String[] args) {
		problem1 a=new problem1("amulya",40000,"tcs");
		
		System.out.println("Enter the EmployeeName:"+a.EmployeeName);
		System.out.println("Enter the salary:"+a.salary);
		System.out.println("Enter the companyName:"+a.companyName);
		
		
		
	}

}
