package com.java.oops_Inheritance;
class Device{
	private String brand;
	private double price;
	 public Device(String brand,double price) {
		 this.brand=brand;
		 this.price=price;
		
	}
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
	void displayDetails() {
		System.out.println(brand +" ");
		System.out.println(price+" ");
	}
		
	
}


class Laptop extends Device{
	String ram;
	String processor;
	
	public Laptop(String brand, double price) {
		super(brand, price);
		
	}
	
	void cunIDE() {
		
	}

	
	
}
public class Vcube {

	public static void main(String[] args) {
		

	}

}
