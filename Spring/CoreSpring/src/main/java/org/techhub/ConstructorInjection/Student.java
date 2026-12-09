/*Assignment 1: Student Management System
Scenario:
A college wants to develop a Student Management System to maintain student information. The
application should store student details and display complete information using Spring Constructor
Injection.
Requirements:
Create a class named Student with the following properties:
Property Data
Type
studentId int
studentName String
courseName String
fees double
instituteName String
academicYear String
placementEligibl
e boolean
Functional Requirements:
1. Create a parameterized constructor to initialize all properties.
2. Use constructor injection to provide values to all properties.
3. Create a method to display complete student information.
4. Configure the class as a Spring bean using XML configuration.
5. Inject all values using the appropriate XML constructor arguments.
6. Retrieve the bean from the Spring container.
7. Display student information through the Main class.
Expected Output:
Student Management System

Student ID: 101

Student Name: Rahul Sharma
Course Name: Java Full Stack
Fees: 45000.0
Institute Name: ABC Institute
Academic Year: 2026-2027
Placement Eligible: true*/

package org.techhub.ConstructorInjection;

public class Student {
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


	public String getCoursename() {
		return coursename;
	}


	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}


	public double getFees() {
		return fees;
	}


	public void setFees(double fees) {
		this.fees = fees;
	}


	public String getInstitutename() {
		return institutename;
	}


	public void setInstitutename(String institutename) {
		this.institutename = institutename;
	}


	public String getAcdimicyear() {
		return acdimicyear;
	}


	public void setAcdimicyear(String acdimicyear) {
		this.acdimicyear = acdimicyear;
	}


	public boolean isPlacementEligibl() {
		return placementEligibl;
	}


	public void setPlacementEligibl(boolean placementEligibl) {
		this.placementEligibl = placementEligibl;
	}


	private String name;
	private String coursename;
	private double fees;
	private String institutename;
	private  String acdimicyear;
	private  boolean placementEligibl;
	
	
	Student(int id,String name,String coursename,double fees,String institutename,String acdimicyear,boolean placementEligibl){
		this.id=id;
		this.name=name;
		this.coursename=coursename;
		this.fees=fees;
		this.institutename=institutename;
		this.acdimicyear=acdimicyear;
		this.placementEligibl=placementEligibl;
	}
	
	public void display() {
		
		System.out.println("student management system");
		 System.out.println(name+"\n"+ coursename+"\n"+ fees+"\n"+ institutename+"\n"+acdimicyear+"\n"+placementEligibl);
		}
	}


