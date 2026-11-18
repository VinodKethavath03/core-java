package com.java.oops_Encapsulation;

public class Employee {
	private int id;
	private String name;
	private double salary;
	private String password;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getPassword() {

		return password;
	}

	public void setPassword(String password) {
		if (password != null && password.length() >= 8) {
			this.password = password;
			System.out.println("Password set successfully");
		} else {
			System.out.println("Invalid password! Minimum 8 characters required.");
		}

	}

	public static void main(String[] args) {
	}

}

class TestDemo {
	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.setId(101);
		e1.setName("vinod");
		e1.setSalary(100000.0);
		e1.setPassword("Vinod@03");

		System.out.println(e1.getId());
		System.out.println(e1.getName());
		System.out.println(e1.getSalary());
		System.out.println(e1.getPassword());

	}

}
