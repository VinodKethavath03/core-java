package com.java.oops_Polymorphism;

public class Vcube {

	public static void main(String[] args) {
		Laptop l=new Laptop();
		l.setBrand("HP");
		l.setPrice(72000.0);
		l.setRam("16GB");
		l.setProcessor("Intel i5");
		System.out.println("Laptop Details");
		l.Displaydetails();
		l.compilecode();
		l.runIDE();
		
		System.out.println("*********************************************");
		
		Mobile m=new Mobile();
		m.setBrand("One Plus");
		m.setPrice(32000.0);
		m.setCamera("50MP");
		m.setBattery("50000mAh");
		System.out.println("Mobile Details");
		m.Displaydetails();
		m.makeCall();
		m.takePhoto();
		System.out.println("*********************************************");
		
		Device d1=new Laptop();

		Device d2=new Mobile();	
		d1.Displaydetails();
		d2.Displaydetails();
		

	}

}
