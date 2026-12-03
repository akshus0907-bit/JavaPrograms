/*Assignment 9: Sort Employees Based on Salary
Description:
Create an Employee class containing employee ID, employee name, and salary.
Sort employees based on salary in ascending order.
Requirements:
•	Create an Employee class.
•	Store multiple Employee objects in an ArrayList.
•	Use sorted() and Comparator.comparing().
•	Sort employees based on salary.
Input:
ID	Name	Salary
101	Amit	45000
102	Rahul	30000
103	Sneha	60000
104	Priya	40000
Expected Output:
ID	Name	Salary
102	Rahul	30000
104	Priya	40000
101	Amit	45000
103	Sneha	60000*/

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
public class SortEmployee{
	public static void main(String[]args){
		List<Employee>list=new ArrayList<Employee>();
		list.add(new Employee(1,"ABC",2000));
		list.add(new Employee(2,"PQR",30049));
		list.add(new Employee(3,"XYZ",3242));
		
		Function<Employee,Integer>f=new Function<Employee,Integer>(){
			public Integer apply(Employee e){
				return e.getsalary();
			}
		};
		
		Stream<Employee>s=list.stream();
		Stream<Employee>s1=s.sorted(Comparator.comparing(f));
		
		Consumer<Employee>c=new Consumer<Employee>(){
			public void accept(Employee e){
				System.out.println(e.getid()+"\t"+e.getname()+"\t"+e.getsalary());
			}
		};
		s1.forEach(c);
	}
}

