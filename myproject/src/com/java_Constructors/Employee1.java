package com.java_Constructors;

public class Employee1 {

	int empId;
	String empName;
	double salary;
	int deptNo;
	double bonus;
	double totalSalary;

	Employee1(int empId, String empName, double salary) {
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;

	}


	double calculateBonus() {
		 bonus=salary*0.10; 
		 return bonus;
	}

	double totalSalary() {
		
		totalSalary=salary + bonus;
		return totalSalary;
	}

	public static void main(String[] args) {
		System.out.println("Main started");
		Employee1 e = new Employee1(101, "Ram", 25000.0);
		e.calculateBonus();
		e.totalSalary();
		e.displayEmpDetails();
		e.getDeptNo();

	}

	void displayEmpDetails() {
		System.out.println("EmployeeId :" + empId);
		System.out.println("Employee_Name :" + empName);
		System.out.println("Employee_Salary :" + salary);
		System.out.println("Bonus(10%):" + bonus);
		System.out.println("TotalSalary:" + totalSalary);
		System.out.println("Department Number:"+ getDeptNo());// method called and execute return value

	}
	
	int getDeptNo() {
		deptNo=(empId/100);
		return deptNo;
	}

}
