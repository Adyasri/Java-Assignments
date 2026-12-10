package com.constructors;

public class Book {
	String bookName;
	double price;
	Book(String bookName,double price){
		System.out.println("Parameterized constructor called");
		this.bookName=bookName;
		this.price=price;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	System.out.println("Main method Started");
	Book b1=new Book("Twisted love",300.00);
	b1.displayInfo();
	Book b2=new Book("TSITP",4685.00);
	b2.displayInfo();
	System.out.println("Main method ended");

	}
	void displayInfo() {
		System.out.println("BookName is:"+ bookName);
		System.out.println("Price of the Book is:"+ price);
		System.out.println("*******************");
	}

}
