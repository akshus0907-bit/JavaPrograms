/*Assignment 15: Remove Employees Whose Salary Is Below 30,000
Description:
Create an Employee class containing employee ID, name, and salary. Generate a new employee list containing only employees whose salary is greater than or equal to 30,000.
Requirements:
•	Use filter().
•	Apply salary-based filtering.
•	Collect the eligible employees.
Input:
ID	Name	Salary
101	Amit	25000
102	Rahul	35000
103	Sneha	45000
104	Priya	20000
105	Vikas	50000
Expected Output:
ID	Name	Salary
102	Rahul	35000
103	Sneha	45000
105	Vikas	50000*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class Employee{
	private int id;
	private String name;
	private int salary;
	
	
	Employee(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public void setid(int id){
		this.id=id;
	}
	public int getid(){
		return id;
	}
	public void setname(String name){
		this.name=name;
	}
	public String getname(){
		return name;
	}
	public void setsalary(int salary){
		this.salary=salary;
	}
	public int getsalary(){
		return salary;
	}
	
}
public class EmployeeApp{
	public static void main(String[]args){
		List<Employee>list=new ArrayList<Employee>();
		list.add(new Employee(1,"ABC",300000));
		list.add(new Employee(2,"pqr",2000));
		list.add(new Employee(3,"xyz",500050));
		Stream<Employee>s1=list.stream();
		Predicate<Employee>p=new Predicate<Employee>(){
			public boolean  test(Employee e){
				return e.getsalary()>30000;
			}
		};
		Stream<Employee>s2=s1.filter(p);
		Consumer<Employee>c=new Consumer<Employee>(){
			public void accept(Employee e){
				System.out.println(e.getid()+"\t"+e.getname()+"\t"+e.getsalary());
			}
			
		};	
		s2.forEach(c);
		}
}
