package com.constructors;

public class Vehicle {
	String brand=null;
	String model=null;
	String color=null;
	double price=0.0;
	Vehicle(){
		System.out.println("no arg constructor called frm vehicle");
	}
	Vehicle(String brand,String model,String color,double price){
		super();
		this.brand=brand;
		this.model=model;
		this.color=color;
		this.price=price;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started from vehicle");

	}

}
class Scooty extends Vehicle{
	String brand="honda";
	String model="Activa";
	String color="White";
	double price=150000;
	Scooty(){
		System.out.println("no arg called from scooty");
	}
	public static void main(String[] args) {
		System.out.println("main method started from scooty");
		Scooty s1=new Scooty();
		s1.scootyInfo();
	}
	void scootyInfo() {
		System.out.println("brand of bike:"+super.brand);
		System.out.println("model of bike:"+super.model);
		System.out.println("color of bike:"+super.color);
		System.out.println("price of bike:"+super.price);
	}
}
