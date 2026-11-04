package com.java_LogicalStmts;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		System.out.println("main started");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		
		System.out.println("Enter a number:");
		int b=sc.nextInt();
		
		System.out.println("Enter a symbol +,-,*,/,%");
		char symb=sc.next().charAt(0);
		
		
		switch (symb) {
		case '+' -> System.out.println(a+b);
		case '-' -> System.out.println(a-b);
		case '*' -> System.out.println(a*b);
		case '/' -> System.out.println(a/b);
		case '%' -> System.out.println(a%b);
		default->
		System.out.println("invalid ");
		}
	}
}
		
			
			
		
		
			
		
	


