package com.java_LogicalStmts;

import java.util.Scanner;

public class VotingElgibility {
	// age,
	// citizenship, and
	// voter ID

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Are You Indian Citizenship");
		boolean indiancitizenship = sc.nextBoolean();

		if (indiancitizenship) {

			System.out.println("You are Eligible");
			System.out.println("Enter age");
			int age = sc.nextInt();

			if (age > 18) {

				System.out.println("You are Eligible for Voting");

				System.out.println("Does You Have VoterId");
				boolean voterid = sc.nextBoolean();
				
				if (voterid) {
					System.out.println("You are Eligible");
				} else {
					System.out.println("You are not Eligible");
				}

			} else if (age < 0) {
				System.out.println("Invalid");

			} else if (age < 18) {
				System.out.println("You are not Eligible for Voting");

			}
		} else {
			System.out.println("You are not Eligible");
		}

	}
}
