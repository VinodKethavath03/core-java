package com.java_Constructors;

public class Employee {
	int empId;
	String empName;
	double salary;
	int deptNo;

	Employee(int empId, String empName, double salary) {
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;

	}

	/*
	 * double calculateBonus() {
	 *  bonus=salary*0.10; return bonus; 
	 *  return bonus;
	 *  }
	 */

	double calculateBonus() {
		return salary * 0.10;
	}

	double totalSalary() {
		return salary + calculateBonus();
	}

	public static void main(String[] args) {
		System.out.println("Main started");
		Employee e = new Employee(101, "Ram", 25000.0);
		e.calculateBonus();
		e.totalSalary();
		e.displayEmpDetails();
		e.getDeptNo();

	}

	void displayEmpDetails() {
		System.out.println("EmployeeId :" + empId);
		System.out.println("Employee_Name :" + empName);
		System.out.println("Employee_Salary :" + salary);
		System.out.println("Bonus(10%):" + calculateBonus());
		System.out.println("TotalSalary:" + totalSalary());
		System.out.println("Department Number:"+ getDeptNo());

	}
	
	int getDeptNo() {
		return deptNo=(empId/100);
	}

}
