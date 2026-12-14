package com.constructors;

public class ConsOverloadEx {
	String fname;
	String lname;
	int srollno;
	String branch;
	ConsOverloadEx(String fname,String lname,int srollno,String branch){
		System.out.println("four arg constructor called");
		this.fname=fname;
		this.lname=lname;
		this.srollno=srollno;
		this.branch=branch;
	}
	ConsOverloadEx(String fname,String lname,int srollno){
		System.out.println("three arg constructor called");
		this.fname=fname;
		this.lname=lname;
		this.srollno=srollno;
	}
	ConsOverloadEx(String fname,String lname){
		System.out.println("two arg constructor called");
		this.fname=fname;
		this.lname=lname;
	}
	ConsOverloadEx(String fname){
		System.out.println("one arg constructor called");
		this.fname=fname;
	}
	ConsOverloadEx(){
		System.out.println("no arg constructor called");
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConsOverloadEx s1=new ConsOverloadEx();
		s1.sInfo();
		ConsOverloadEx s2=new ConsOverloadEx("adyasri");
		s2.sInfo();
		ConsOverloadEx s3=new ConsOverloadEx("adysri","pannala");
		s3.sInfo();
		ConsOverloadEx s4=new ConsOverloadEx("adyasri","pannala",1204);
		s4.sInfo();
		ConsOverloadEx s5=new ConsOverloadEx("adyasri","pannala",1204,"IT");
		s5.sInfo();
	}
	void sInfo() {
		System.out.println("Student first name: "+fname);
		System.out.println("Student last name: "+lname);
		System.out.println("Student roll no: "+srollno);
		System.out.println("Student brach name: "+branch);
		System.out.println("******************************");
	}

}
