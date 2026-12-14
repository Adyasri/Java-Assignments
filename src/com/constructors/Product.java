package com.constructors;

public class Product {
	String productName;
	double price;
	Product(String productName,double price){
		this.productName=productName;
		this.price=price;
		}
	Product(Product p){
		this.productName=p.productName;
		this.price=p.price;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started");
		Product p1=new Product("Sugar",300.00);
		p1.display();
		Product p2=new Product(p1);
		p2.display();
		System.out.println("main method ended");

	}
	void display() {
		System.out.println("Name of the product: "+productName);
		System.out.println("Price of the product: "+price);
		System.out.println("***************");
	}

}
