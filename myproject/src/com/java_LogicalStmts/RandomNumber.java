package com.java_LogicalStmts;

import java.util.Random;
import java.util.Scanner;

// Generate a random number between 1 and 100.
public class RandomNumber {

	public static void main(String[] args) {
		Random r=new Random();
		Scanner sc=new Scanner(System.in);
		
		boolean status=false;
		int randNum=r.nextInt(100+1);
		for (int i=1; i<=3;i++) {
			System.out.println("Enter guess number");
			 
			int guess=sc.nextInt();
			if(randNum==guess) {
				System.out.println("Guessed correct number");
				status=true;
				break;
			}else if(guess<randNum) {
				if(i==3) {
					continue;
				}
				System.out.println("Guessed number is lessthan random number");
			}else {
				if(i==3) {
					continue;
				}
				System.out.println("Guessed number is greaterthan random number"); 
			}
			
		}
		if(status)
		{
			System.out.println("Guessed correct number");
		}else {
			System.out.println("Game over");
		}
		System.out.println(""+randNum);
		

	}

}
