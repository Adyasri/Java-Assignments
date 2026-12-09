package com.constructors;

public class Car {
	String brand;
	String model;
	String color;
	double price;
	int year;
	Car(){
		System.out.println("no-arg constructor called");
		brand="unknown";
		model="unknown";
		color="unknown";
		price=100000.00;
		year=2026;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started");

         Car c=new Car();
         c.CarInfo();
         System.out.println("Main method ended");

	}
	void CarInfo() {
		System.out.println("Brand:"+brand);
		System.out.println("model:"+model);
		System.out.println("color:"+color);
		System.out.println("price:"+price);
		System.out.println("year:"+year);	
	}

}
