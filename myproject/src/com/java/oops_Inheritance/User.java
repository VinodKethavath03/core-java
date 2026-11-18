package com.java.oops_Inheritance;
// multilevel inheritance
// by using implements we can override all the methods from another interface or class
public class User {

	public static void main(String[] args) {
		Guest g1=new Guest();
		g1.read();
		
		Developer d1=new Developer();
		d1.read();
		d1.write();
		
		Admin a1=new Admin();
		a1.read();
		a1.write();
		a1.manage();
	}

}
