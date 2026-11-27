package com.java_arrays.Sorting;

public class SelectionSort {

	public static void main(String[] args) {
		int[] arr = { 9, 4, 7, 2, 5, 1, 6, 8 };
		int temp = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			int minIndex = i;
			for (int j = 0 + i; j < arr.length; j++) {
				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;

		}
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + " ");

	}

}
