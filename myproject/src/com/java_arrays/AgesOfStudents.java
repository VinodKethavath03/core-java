package com.java_arrays;

// print ages of 10 students
public class AgesOfStudents {

	public static void main(String[] args) {

		int ages[];// declaration
		ages = new int[10];// creation

		ages[0] = 21;// initialization
		ages[1] = 20;
		ages[2] = 27;
		ages[3] = 22;
		ages[4] = 23;
		ages[5] = 30;
		ages[6] = 26;
		ages[7] = 25;
		ages[8] = 24;
		ages[9] = 29;
// for each loop
		for (int age : ages) {
			System.out.println(age);
		}

	}

}
