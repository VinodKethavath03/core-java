package com.java_arrays;
// WAP to count positive and negative elements in an array.
public class Arrays2 {

	public static void main(String[] args) {
		int nums[]= {-1,-7,2,-8,4,3,-9,-5,11,-10};
		
		int neg=0;
		int pos=0;
		
		for(int i=0;i<nums.length;i++) {
			if(nums[i]<0) {
				neg++;
			}else {
				pos++;
			}
		}
		System.out.println("no of negative numbers:"+neg);
		System.out.println("no of positive numbers:"+pos);
				
		}
		

}
