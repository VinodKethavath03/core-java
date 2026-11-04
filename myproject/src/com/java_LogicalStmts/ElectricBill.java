package com.java_LogicalStmts;

import java.util.Scanner;

public class ElectricBill {
	
	
		

	public static void main(String[] args) {
		System.out.println("Main started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter You are ConnectionType");
		String connectionType=sc.nextLine().toLowerCase();
		System.out.println("Enter Units");
		int units=sc.nextInt();
		double bill=0;
	
		
		
		switch(connectionType) {
		case "domestic_connection":{
			if(units<0) {
				
				
					System.out.println("Invalid");
				}else if(units<=100) {
					bill=bill+units*2;
					
				
			}else if(units<=300) {
				bill=bill+100*2+(units-100)*2.5;
			}else {
				bill=bill+100*2+200*2.5+(units-300)*3;
			}
			
		}
		case "Commercial Connection":{
			if(units<0) {
				
				
				System.out.println("Invalid");
			}else if(units<=100) {
				bill=bill+units*4;
				
			
		}else if(units<=300) {
			bill=bill+100*2+(units-100)*2.5;
		}else {
			bill=bill+100*2+200*2.5+(units-300)*3;
		}
			
		}
		}

	}

}
