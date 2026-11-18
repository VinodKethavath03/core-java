package com.java.oops_Inheritance;
class Vehcile{
	String name;
	int speed;
	
	Vehcile(String name ,int speed) {
		this.name=name;
		this.speed=speed;
		

	}
	void start() {
		System.out.println("starting:"+name);
		
	}
	void stop() {
		System.out.println("stoping:"+name);
		
	}
	void display() {
		System.out.println("vehicle name:"+name);
		System.out.println("speed:"+speed +"kmph");
	}
}


class Car extends Vehcile{
	Car(String name,int speed){
		super(name, speed);
	}
	
	void openSunRoof() {
		System.out.println("Sunroof:"+name);
	}
}

class Bike extends Vehcile{
	Bike(String name,int speed) {
		super(name, speed);
		
	}
	
	void doWheelie() {
		System.out.println("Bike is doWheelie:"+name);
	}
}


class Truck extends Vehcile{
	Truck(String name,int speed) {
		super(name, speed);
		
	}
	void loadCargo() {
		System.out.println("loadCargo:"+name);
	}
}



public class VehcileMgmtSystem {

	public static void main(String[] args) {
		
		Car c1=new Car("Ferrari", 240);
		c1.display();
		c1.start();
		c1.openSunRoof();
		c1.stop();
		
		System.out.println("***************************************");
		
		Bike b1=new Bike("Xpulse 210", 160);
		b1.display();
		b1.start();
		b1.doWheelie();
		b1.stop();
		
		System.out.println("***************************************");
		
		Truck t1=new Truck("Bharath Benz", 100);
		t1.display();
		t1.start();
		t1.loadCargo();
		t1.stop();
		
		

	}

}
