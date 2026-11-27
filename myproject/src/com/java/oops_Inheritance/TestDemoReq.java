package com.java.oops_Inheritance;



class vehcile1{
	int speed=50;
	
	void display() {
		System.out.println("Speed of vehcile:"+speed);
	}
	
}

class Car1 extends vehcile1{
	int speed=100;
	@Override
	void display() {
		System.out.println("Speed of car:"+speed);
	}
	
}



public class TestDemoReq {
	

	public static void main(String[] args) {
		
		vehcile1 v1=new Car1();
		
		v1.display();
		
		
		
		
	
		

	}

}
