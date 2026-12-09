/* Employee Management System

Create an Employee class with the following requirements:
1. Declare id, name, and salary as private variables.
2. Create getter and setter methods for all variables.
3. Salary should not accept negative values.
4. Create a displayDetails() method to display employee details.
Expected output:
Employee ID: 101
Employee Name: Akshata
Employee Salary: 30000
Invalid Salary*/
import java.util.*;
class Employee{
	private int id;
	private String name;
	private int salary;
	
	Employee(){}
	
	Employee(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public void setid(int id){
		this.id=id;
	}
	public void setname(String name){
		this.name=name;
	}
	
	public void setsalary(int salary){
		if(salary>0){
		this.salary=salary;
		}
	}
	public int getid(){
		return id;
	}
	public String getname(){
		return name;
	}
	public int getsalary(){
		return salary;
	}
	public void display(){
		System.out.println(getid()+"\n"+getname()+"\n"+getsalary());
	}
}
public class EmployeeManagement{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter id");
		int id=in.nextInt();
		in.nextLine();
		
		System.out.println("enter name");
		String name=in.nextLine();
		
		System.out.println("enter salary");
		int salary =in.nextInt();
		
		Employee e=new Employee();
		e.setid(id);
		e.setname(name);
		e.setsalary(salary);
		e.display();
		

	}
	
}
	