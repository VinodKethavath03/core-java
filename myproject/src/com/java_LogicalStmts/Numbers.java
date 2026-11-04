package com.java_LogicalStmts;
//Write a Java program to print numbers from 1 to 20 using a for loop.

import java.util.Scanner;

public class Numbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number upto what value you need");
		int n=sc.nextInt();
		
		int i=0;
		
		
		for(i=1;i<=n;i++) {
			System.out.print(" "+i);
			
		}

	}

}
