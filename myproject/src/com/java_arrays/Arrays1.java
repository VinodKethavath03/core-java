package com.java_arrays;
// WAP to count even and odd elements in an array.
public class Arrays1 {

	public static void main(String[] args) {
		int arr[]= {1,2,5,4,8,3,6,7,9,10,11,15};
		
		int even=0;
		int odd=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even ++;
			}else {
				odd ++;
			}
		}
		System.out.println("even number:"+even);
		System.out.println("odd number:"+odd);

	}

}
