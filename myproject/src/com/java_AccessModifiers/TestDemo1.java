package com.java_AccessModifiers;
/*
 * we cannot create private class directly.
 * we can create private cls inside the cls and interface inside the cls
 * we cannot create private interface directly.
 */
 class TestDemo1 {
	 
	 // private data members
	private int id1;
	private String name1;
	
	/*
	 * private TestDemo1() { 
	 * System.out.println("no arg called"); }
	 */
	
	{
		System.out.println("instance Block");
	}
	
	static {
		System.out.println("Static Block");
	}
	
	private void method1() {
		System.out.println("Method1 called");
	}

	public static void main(String[] args) {
		System.out.println(" main Method called");
		TestDemo1 t1=new TestDemo1();
		
		// we can access private data members with in the class
		System.out.println(t1.id1);
		System.out.println(t1.name1);
		t1.method1();
		
		
		System.out.println("Main method ended");
		
	

	}
	// we can create private cls inside the cls and interface inside the cls
	private class Test{
		
	}
	private interface In1{
		
	}

}
