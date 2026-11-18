package com.java_arrays;

import java.util.Arrays;

public class RoundingOfElements {

	public static void main(String[] args) {
		int arr[]= {99,95,71,84,81,75,60};
		
		for(int i=0;i<arr.length;i++) {
			int num=arr[i]/10;
			int rem=arr[i]%10;
			if(rem>5) {
				arr[i]=(num+1)*10;
			}else {
				arr[i]=num*10;
			}
			
		}System.out.println(Arrays.toString(arr));
		

	}

}
