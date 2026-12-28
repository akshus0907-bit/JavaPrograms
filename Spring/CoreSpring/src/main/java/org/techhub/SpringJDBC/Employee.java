package org.techhub.SpringJDBC;

public class Employee {
	private int id;
	private String name;
	private int Sal;
	
	public Employee() {}
	public Employee(int is , String name,int Sal) {
		this.id=id;
		this.name=name;
		this.Sal=Sal;
	}
	public void setId(int id) {
		this.id=id;
	}
	public void setName(String name) {
	this.name=name;
	}
	public void setSal(int Sal) {
		this.Sal=Sal;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getSal() {
		return Sal;
	}

}
