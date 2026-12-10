package com.constructors;

public class RetailStore {
	String itemName;
	double price;
	int expireYear;
	int manufacYear;
	 RetailStore(String itemName,double price,int expireYear,int manufacYear) {
		this.itemName=itemName;
		this.price=price;
		this.expireYear=expireYear;
		this.manufacYear=manufacYear;
	}
	 RetailStore(String itemName,double price,int expireYear) {
		this(itemName,price,expireYear,2026);
	
	}
    RetailStore(String itemName,double price) {
		this(itemName,price,2028);
	}
    RetailStore(String itemName) {
		this(itemName,300);
	}
	RetailStore(){
		this("sugar");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started");
		RetailStore r1=new RetailStore();
		r1.displayInfo();
		
		RetailStore r2=new RetailStore("salt");
        r2.displayInfo();
        
        RetailStore r3=new RetailStore("salt",500,2022);
        r3.displayInfo();
	}
   void displayInfo() {
	   System.out.println("Item Name:"+itemName);
	   System.out.println("Price of Item:"+price);
	   System.out.println("Year of Expiry:"+expireYear);
	   System.out.println("Year of Manufacture:"+manufacYear);
	   System.out.println("***************");
   }
}
