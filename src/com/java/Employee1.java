package com.java;

public class Employee1 {
	static int id=101;
	 int employeeid;
	String employeename;
	int salary;
	
	Employee1(String employeename,int salary){
		this.employeeid=id++;
		this.employeename=employeename;
		this.salary=salary;
	}
		
	        Employee1(Employee1 a){
			this.employeeid=id++;
			this.employeename=a.employeename;
			this.salary=a.salary;
			
			
		}
		


	public static void main(String[] args) {
	Employee1 a=new Employee1("amulya",30000);
	Employee1 b=new Employee1(a);
	a.display();
	b.display();
	

	}
	void display() {
		System.out.println("enter employeeid:"+employeeid);
		System.out.println("enter employeename:"+employeename);
		System.out.println("enter salary:"+salary);
	}

}
