package com.constructors;

public class Car1 {
	String brand;
	String model;
	String color;
	double price;
	int year;
	Car1(String brand,String model,String color,double price,int year){
		System.out.println("5 Arg constructor");
		this.brand=brand;
		this.model=model;
		this.color=color;
		this.price=price;
		this.year=year;
	}
	Car1(){
		System.out.println("no-arg constructor called");
		brand="unknown";
		model="unknown";
		color="unknown";
		price=100000.00;
		year=2026;
	}
	///One arg constructor
	Car1(String brand){
		System.out.println("One arg Constructor");
		this.brand="b";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started");

        Car1 c=new Car1();
        c.CarInfo();
        
        Car1 c1=new Car1("Kia");
        c.CarInfo();
   
         
        Car1 c2=new Car1("suzuki","Victoris","white",1000000.00,2026);
        c2.CarInfo();
        System.out.println("Main method ended");

        

	}
	void CarInfo() {
		System.out.println("Brand:"+brand);
		System.out.println("model:"+model);
		System.out.println("color:"+color);
		System.out.println("price:"+price);
		System.out.println("year:"+year);
		System.out.println("****************************");
	}

	}


