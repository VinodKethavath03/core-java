package com.java_arrays;

import java.util.Arrays;

public class AddOf_NextAnd_Previous_nums {

	public static void main(String[] args) {
		int arr[]={10,20,30,40,50,60};
		System.out.println(Arrays.toString(arr));
		System.out.println("after process"+Arrays.toString(previousNextSum(arr)));
		

	}
	public static int[] previousNextSum(int[] arr) {
		
		
		int[] nums=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			if(i==0) {
				nums[i]=arr[i]+arr[i+1];
			}
			else if(i==arr.length-1) {
				nums[i]=arr[i]+arr[i-1];
			
			}
			else {
				nums[i]=arr[i-1]+arr[i+1];
			}
		}
		
		return nums;
	}

}
