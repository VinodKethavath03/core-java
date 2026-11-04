package com.java_LogicalStmts;

import java.util.Scanner;

// Write a Java program to find the sum of all numbers from 1 to N that are divisible by both 3 and 5 using a for loop.

public class SumOfNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value");
		int n=sc.nextInt();
		int sum=0;
		
		for(int i=1;i<=n;i++) {
			if(i%3==0 && i%5==0) {
				sum=sum+i;
				System.out.print(""+i);
				
			}
			
		}
		System.out.println(sum);
		

	}

}
