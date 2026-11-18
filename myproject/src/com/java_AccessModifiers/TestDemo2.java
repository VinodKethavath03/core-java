package com.java_AccessModifiers;

public class TestDemo2 {

	public static void main(String[] args) {
		// we can create one cls obj into another cls
		// By using private constructors we can stop creating obj outside of the cls
		TestDemo1 t1 = new TestDemo1();

		/*
		 * we cannot access private data members outside the class
		 * System.out.println(t1.id1); System.out.println(t1.name1); t1.method1();
		 */

	}

}
