package com.java_LogicalStmts;

import java.util.Scanner;

public class FoodOrderingSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		double totalBill=0;
		
		System.out.println("Select Item from MENU ");
		int menu = sc.nextInt();
		
		System.out.println("Enter the quantity");
		int quantity =sc.nextInt();
		
		
		
		switch (menu) {
		case 1->{
			System.out.println("Pizza price is 200rs");
			int pizzaPrice=200;
			 totalBill =pizzaPrice*quantity;
			
		}
		
		case 2->{
			System.out.println("Burger price is 120rs");
			int burgerPrice=120;
			totalBill =burgerPrice*quantity;
		}
		case 3->{
			System.out.println("Biryani Price is 180rs");
			int biryaniPrice=200;
			totalBill =biryaniPrice*quantity;
		}
		case 4->{
			System.out.println("Noodles price is 100");
			int noodlesPrice=200;
			totalBill =noodlesPrice*quantity;
		}
		default -> System.out.println("Entered Item is Not Available");

	}
		System.out.println("TotalBill is:"+totalBill);

}}
