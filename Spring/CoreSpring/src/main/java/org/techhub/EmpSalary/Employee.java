/*Assignment 2: Employee Salary Management System
Scenario:
A software company wants to develop an Employee Salary Management System to maintain
employee details and calculate annual salary, bonus, tax, and final salary.
The application should use Spring Constructor Injection to initialize employee and salary-related
information.
Requirements:
Create a class named Employee with the following properties:
Property Data
Type
employeeId int
employeeName String
department String
monthlySalary double
companyName String
bonusPercentage double
taxPercentage double
salarySlipEnabled boolean
Functional Requirements:
1. Create a parameterized constructor to initialize all properties.
2. Use constructor injection to provide values to all properties.
3. Create a method to calculate annual salary.
4. Create a method to calculate annual bonus.
5. Create a method to calculate annual tax.
6. Calculate final annual salary after deducting tax.

7. Create a method to display complete employee salary details.
8. Configure the class as a Spring bean using XML configuration.
9. Inject all values using XML constructor arguments.
10. Retrieve the bean from the Spring container and display employee salary details.
Expected Output:
Employee Salary Management System

Company Name: Tech Solutions Pvt Ltd

Employee ID: 501
Employee Name: Amit Patil
Department: Development
Monthly Salary: 50000.0

Annual Salary: 600000.0
Annual Bonus: 60000.0
Tax Amount: 66000.0
Final Annual Salary: 594000.0

Salary Slip Enabled: true
Common Instructions
1. Use Spring Core.
2. Use XML-based configuration.
3. Use constructor injection only.
4. Use primitive and String parameters only.
5. Do not use object dependency injection.
6. Do not use setter injection.
7. Do not use Spring annotations.
8. Create a Main class to load the Spring container and execute the application.
9. Do not use source code from online references; implement the assignments independently.*/






package org.techhub.EmpSalary;

public class Employee {
	private int emp_id;
	public int getEmp_id() {
		return emp_id;
	}


	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}


	public String getEmp_name() {
		return emp_name;
	}


	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}


	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public double getMonthlysalary() {
		return monthlysalary;
	}


	public void setMonthlysalary(double monthlysalary) {
		this.monthlysalary = monthlysalary;
	}


	public String getCompanyname() {
		return companyname;
	}


	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}


	public double getBonuspercentage() {
		return bonuspercentage;
	}


	public void setBonuspercentage(double bonuspercentage) {
		this.bonuspercentage = bonuspercentage;
	}


	public double getTaxpercentage() {
		return taxpercentage;
	}


	public void setTaxpercentage(double taxpercentage) {
		this.taxpercentage = taxpercentage;
	}


	public boolean isSalarySlipEnabled() {
		return salarySlipEnabled;
	}


	public void setSalarySlipEnabled(boolean salarySlipEnabled) {
		this.salarySlipEnabled = salarySlipEnabled;
	}


	private String emp_name;
	private String department;
	private double monthlysalary;
	private String companyname;
	private double bonuspercentage;
	private double taxpercentage;
	private boolean salarySlipEnabled;
	
	
	Employee( int emp_id, String emp_name, String department, double monthlysalary,String companyname, double bonuspercentage,
			double taxpercentage,boolean salarySlipEnabled){
		
		
		this.emp_id=emp_id;
		this.emp_name=emp_name;
		this.department=department;
		this.monthlysalary=monthlysalary;
		this.companyname=companyname;
		this.bonuspercentage=bonuspercentage;
		this.taxpercentage=taxpercentage;
		this.salarySlipEnabled=salarySlipEnabled;
		
	}
	
	
	public double calculateAnnunalSalary() {
		return monthlysalary*12;
		
		
	}
	public double calculateAnnualBonus() {
		double  annualsalary=calculateAnnunalSalary();
		return (annualsalary*bonuspercentage)/100;
		
	}
	public double calculateannualTax() {
		double annualsalary=calculateAnnunalSalary();
		double bonus=calculateAnnualBonus();
		
		double totalIncome=annualsalary+bonus;
		return (totalIncome*taxpercentage)/100;
		
	}
	
	public double calculatefinalsalary() {
		
		

		    double annualSalary = calculateAnnunalSalary() ;

		    double bonus = calculateAnnualBonus();

		    double tax = calculateannualTax();

		    double finalSalary = annualSalary + bonus - tax;

		    return finalSalary;
		
		
	}
	public void display() {
		  System.out.println("Employee Salary Management System");

	        System.out.println("Company Name: " + companyname);
	        System.out.println("Employee ID: " + emp_id);
	        System.out.println("Employee Name: " + emp_name);
	        System.out.println("Department: " + department);
	        System.out.println("Monthly Salary: " + monthlysalary);

	        System.out.println("Annual Salary: " +calculateAnnunalSalary());
	        System.out.println("Annual Bonus: " + calculateAnnualBonus());
	        System.out.println("Tax Amount: " + calculateannualTax());

	        System.out.println("Final Annual Salary: "
	                + calculatefinalsalary());
	}
	
	
	

}
