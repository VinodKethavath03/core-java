package com.java_LogicalStmts;

import java.util.Scanner;

class NthPrime {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter N value:");
		int n = sc.nextInt();

		int count = 0;
		int num = 2;

		while (count < n) {

			boolean isPrime = true;

			for (int i = 2; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}

			if (isPrime) {
				count++;
			}

			if (count == n) {
				System.out.println(n + "th Prime Number: " + num);
			}

			num++;
		}

		sc.close();
	}
}
