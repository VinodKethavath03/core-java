package com.java.oops_Polymorphism;



public class Device {
	private String brand;
	private double price;
	
	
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
	
	public void Displaydetails() {
		System.out.println("Brand:"+ brand);
		System.out.println("Price:"+price);
		
	}
	

}
// *******************************************************
class Laptop extends Device{
	String ram;
	String processor;
	
	public String getRam() {
		return ram;
	}
	public void setRam(String ram) {
		this.ram = ram;
	}
	public String getProcessor() {
		return processor;
	}
	public void setProcessor(String processor) {
		this.processor = processor;
	}
	public void runIDE() {
		System.out.println("system is running code");
		
	}
	public void compilecode() {
		System.out.println("system is compiling code");
		
	}
	@Override
	public String getBrand() {
		// TODO Auto-generated method stub
		return super.getBrand();
	}
	@Override
	public void setBrand(String brand) {
		// TODO Auto-generated method stub
		super.setBrand(brand);
	}
	@Override
	public double getPrice() {
		// TODO Auto-generated method stub
		return super.getPrice();
	}
	@Override
	public void setPrice(double price) {
		// TODO Auto-generated method stub
		super.setPrice(price);
	}
	@Override
	public void Displaydetails() {
		
		super.Displaydetails();
		System.out.println("Random Access Memory:"+ram);
		System.out.println("Processor:"+processor);
	}
	
	
	
	
	
}
// ********************************************************
class Mobile extends Device{
	String camera;
	String battery;
	
	public String getCamera() {
		return camera;
	}

	public void setCamera(String camera) {
		this.camera = camera;
	}

	public String getBattery() {
		return battery;
	}

	public void setBattery(String battery) {
		this.battery = battery;
	}

	public void makeCall() {
		System.out.println("Through Mobile we can make call");
		
		
	}
	
	public void takePhoto() {
		System.out.println("Camera is used to take Photos");
		
	}

	@Override
	public String getBrand() {
		// TODO Auto-generated method stub
		return super.getBrand();
	}

	@Override
	public void setBrand(String brand) {
		// TODO Auto-generated method stub
		super.setBrand(brand);
	}

	@Override
	public double getPrice() {
		// TODO Auto-generated method stub
		return super.getPrice();
	}

	@Override
	public void setPrice(double price) {
		// TODO Auto-generated method stub
		super.setPrice(price);
	}

	@Override
	public void Displaydetails() {
		
		super.Displaydetails();
		System.out.println("Camera:"+camera);
		System.out.println("Battery:"+battery);
	}

	
	
}
