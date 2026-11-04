package com.java_LogicalStmts;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Student marks");
		int marks=sc.nextInt();
		
		if(marks>=90) {
			System.out.println("GRADE A");
			
		}else if(marks>=80){
			System.out.println("GRADE B");
		}else if(marks>=70) {
		System.out.println("GRADE C");
		}else if(marks>=60) {
			System.out.println("GRADE D");
		}else  {
			System.out.println("FAILED");
		}

	}

}
