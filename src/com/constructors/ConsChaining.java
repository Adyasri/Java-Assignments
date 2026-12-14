package com.constructors;

public class ConsChaining {
	String fname;
	String lname;
	int srollno;
	String branch;
	ConsChaining(String fname,String lname,int srollno,String branch){
		this.fname=fname;
		this.lname=lname;
		this.srollno=srollno;
		this.branch=branch;
	}
	ConsChaining(String fname,String lname,int srollno){
		this(fname,lname,srollno,"IT");
	}
	ConsChaining(String fname,String lname){
		this(fname,lname,1204);
	}
	ConsChaining(String fname){
		this(fname,"pannala");
	}
	ConsChaining(){
		this("adya");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConsChaining c1=new ConsChaining();
		c1.info();
		ConsChaining c2=new ConsChaining("Ankitha");
		c2.info();
		
	}
 void info() {
	 System.out.println("Student first name: "+fname);
		System.out.println("Student last name: "+lname);
		System.out.println("Student roll no: "+srollno);
		System.out.println("Student brach name: "+branch);
		System.out.println("******************************");
 }
}
