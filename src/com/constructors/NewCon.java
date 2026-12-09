package com.constructors;

public class NewCon {
	int id;
	String name;
	double sal;
	NewCon(){
	System.out.println("No arg constructor");
	}
	
	NewCon(int id,String name,double sal){
		System.out.println("Parameterized Constructor");
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started");
		NewCon s1=new NewCon();
		
		s1.id=101;
		s1.name="adya";
		s1.sal=5000000.00;
		s1.StudentInfo();
		
		NewCon s2=new NewCon(102,"ankitha",60000.00);
		s1.StudentInfo();
		System.out.println("Main method ended");
	}
	void StudentInfo() {
		System.out.println("Name:"+name);
		System.out.println("Id:"+id);
		System.out.println("Salary:"+sal);
		
	}

}
