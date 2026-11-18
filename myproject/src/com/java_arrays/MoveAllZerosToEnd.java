package com.java_arrays;

import java.util.Arrays;

//  WAp to moves all zero to end eg: arr={1,0,3,2,0,9,0,8,0,7}
public class MoveAllZerosToEnd {

	public static void main(String[] args) {
		int []arr= {1,0,3,2,0,9,0,8,0,7};
		
		int l=0;
		int r=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[r]==0) {
				int temp=arr[l];
				arr[l]=arr[r];
				arr[r]=temp;
				l++;
				
			}
			r++;
			
		}
		System.out.println(Arrays.toString(arr));
		

	}

}
