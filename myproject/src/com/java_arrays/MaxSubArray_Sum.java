package com.java_arrays;
/*
 * Write java program for Finding maxsubArray sum 
 * Eg:int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
 */


public class MaxSubArray_Sum {
	
	public static void main(String[] args) {
		int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5,-4};
		int maxSum=Integer.MIN_VALUE;
		
		for(int i=0;i<nums.length;i++) {
			int sum=0;
			
			for(int j=i;j<nums.length;j++) {
				sum=sum+nums[j];
				if(sum>maxSum) {
					maxSum=sum;
				}
				
			}
		}
		System.out.println("maxSum is:"+maxSum);
	

	}

}
