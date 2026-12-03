/*Assignment 19: Find the Top 3 Highest-Paid Employees
Description:
Create an Employee class with employee ID, employee name, department, and salary.
Find the top three highest-paid employees using the Stream API.
Requirements:
•	Use sorted().
•	Use Comparator.comparing().
•	Use limit().
•	Sort salary in descending order.
•	Display only the top three employees.
Input:
ID	Name	Department	Salary
101	Amit	IT	45000
102	Rahul	HR	30000
103	Sneha	IT	80000
104	Priya	Finance	60000
105	Vikas	IT	90000
106	Neha	HR	55000
Expected Output:
ID	Name	Department	Salary
105	Vikas	IT	90000
103	Sneha	IT	80000
104	Priya	Finance	60000*/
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

public class Employees{
	public static void main(String[]args){
		List<Employee>list=new ArrayList<Employee>();
		list.add(new Employee(1,"ABC",2000));
		list.add(new Employee(2,"PQR",30049));
		list.add(new Employee(3,"XYZ",3242));
		
		Stream<Employee>s=list.stream();
		Function<Employee,Integer >f=new Function<Employee,Integer>(){
			public Integer apply(Employee e){
				return e.getsalary();
			}
		};
		Stream<Employee>s2=s.sorted(Comparator.comparing(f).reversed());
		Stream<Employee>s3=s2.limit(3);
		Consumer<Employee>c=new Consumer<Employee>(){
			public void accept(Employee e){
				System.out.println(e.getid()+"\t"+e.getname()+"\t"+e.getsalary());
			}
		};
		s3.forEach(c);
	}
}