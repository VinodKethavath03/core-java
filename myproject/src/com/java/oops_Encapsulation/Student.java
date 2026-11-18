package com.java.oops_Encapsulation;

public class Student {
	private int roll_number;
	private String name;
	private boolean isAttended;
	
	public Student(int roll_number) {
		this.roll_number=roll_number;
	}
	public void setStudentAttendence(boolean flag) {
		if(!isAttended)
		isAttended=flag;
		System.out.println("Teacher assingned attendence to students");
	}
	public boolean getStudentAttendence(boolean flase) {
		
		System.out.println("Teacher accessed students attendence  ");
		return isAttended;
	}
	public int getRoll_number() {
		return roll_number;
	}
	public void setRoll_number(int roll_number) {
		this.roll_number = roll_number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	


	

}
