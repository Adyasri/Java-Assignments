package com.constructors;

public class CopyCons {
	    String name;
		int age;
		String branch;
		CopyCons(){
			
		}
		CopyCons( String name,int age,String branch){
			this.name=name;
			this.age=age;
			this.branch=branch;
		}
	   CopyCons(CopyCons c){
		   this.name=c.name;
		   this.age=c.age;
		   this.branch=c.branch;
	   }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CopyCons c1=new CopyCons();
		c1.copyInfo();
		CopyCons c2=new CopyCons("adya",21,"it");
		c2.copyInfo();
		CopyCons c3=new CopyCons(c2);
		c3.copyInfo();

	}
	void copyInfo() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(branch);
		System.out.println("*****************************");
	}

}
