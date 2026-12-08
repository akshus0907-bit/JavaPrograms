/*Assignment 2: Employee Management System
Problem Statement:  Develop an Employee Management System using a single POJO class named Employee.
Description:
Create an Employee class with the following properties:
1. Employee ID
2. Employee Name
3. Department
4. Designation
5. Salary

Requirements:
Declare all variables as private.
Create setter methods for injecting values.
Create a method to display employee information.
Create an object of the Employee class.
Inject employee details using setter methods only.
Display all employee information.

Expected Output:
Employee ID: 501
Employee Name: Amit Sharma
Department: IT
Designation: Software Developer
Salary: 45000
*/




package org.techhub.Employee;

public class Employee {
	private int id;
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	private String name;
	private String department;
	private String designation;
	private int salary;
	
	
	public void display() {
		System.out.println(id+"\t"+name+"\t"+department+"\t"+designation+"\t"+ salary);
	}
	

}
