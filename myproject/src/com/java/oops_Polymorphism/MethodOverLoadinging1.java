package com.java.oops_Polymorphism;
// Method Over Loading 
// -same method name and different parameters or different datatypes is called as MOL
public class MethodOverLoadinging1 {
	public void add(int a, int b) {
		int sum=a+b;
		System.out.println("sum of two numbers:"+sum);
		
	}
	public void add(int a,int b, int c) {
		int sum=a+b+c;
		System.out.println("sum of three numbers:"+sum);
		
	}
	public static void main(String[] args) {
		MethodOverLoadinging1 m=new MethodOverLoadinging1();
		m.add(10,20);
		m.add(10, 20, 30);
		System.out.println();
		
	}

}
