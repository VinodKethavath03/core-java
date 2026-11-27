package com.java_arrays;

import java.util.Arrays;

public class ProdOfArrayExceptSelfEle {

	public static void main(String[] args) {
		int[] arr={1,2,3,4,5};
		
		int[] product=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			int res=1;
			for(int j=0;j<arr.length;j++) {
				if(i!=j) {
					res=res*arr[j];
				}
				else {
					continue;
				}
			}
			product[i]=res;
			
			
		}
		System.out.print("Resulted Array: ");
		System.out.println(Arrays.toString(product));
		
		
		//for(int i=0;i<arr.length;i++) {
		//System.out.print(product[i]+" ");
		//}

	}

}
