package com.java_LogicalStmts;

import java.util.Scanner;

public class IsPrime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n =sc.nextInt();
		
		boolean isPrime=true;
		
		if(n<=1) {
			isPrime=false;
		}
		
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				isPrime=false;
			}
		}
		if(isPrime)
		{
			System.out.println("this is a prime number "+n);
		}
		else {
			System.out.println("NOT A PRIMemnumber");
		}
		sc.close();
	}

}
