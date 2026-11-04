package com.java_LogicalStmts;

import java.util.Scanner;

public class Naukri_NestedIf {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("WELCOME TO NAUKRI");
		
		System.out.println("Enter Your Name");
		String name=sc.nextLine();
		System.out.println("Hi Welcome "+name);
		
		
		System.out.println("Enter  yearOfPassOut");
		int yearOfPassOut=sc.nextInt();
		if(yearOfPassOut<=2025 && yearOfPassOut>=2022) {
			System.out.println("Good!! ");
			System.out.println("Kindly Go For Next Step");
			
			System.out.println("Enter Your Percentage");
			double percentage=sc.nextDouble();
			if(percentage>=80) {
				System.out.println("Nice!!");
				System.out.println("Kindly Go For Next Step");
				
				System.out.println("Are you from Cybersecurity Background(True/False)");
				Boolean cybersecurity=sc.nextBoolean();
				if(cybersecurity) {
					System.out.println("Nice!!");
					System.out.println("You are Eligible for Our Profile");
					
					
					
				}else {
					System.out.println("You are not Eligible");
				}
				
			}else {
				System.out.println("You are not Eligible");
				
			}
			
		}else {
			System.out.println("You are not Eligible");
		}

	}

}
