package org.techhub.BankManagement;

public class Customer {
	private int cust_id;
	public int getCust_id() {
		return cust_id;
	}


	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}


	public String getCust_name() {
		return cust_name;
	}


	public void setCust_name(String cust_name) {
		this.cust_name = cust_name;
	}


	public String getMno() {
		return mno;
	}


	public void setMno(String mno) {
		this.mno = mno;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAdd() {
		return add;
	}


	public void setAdd(String add) {
		this.add = add;
	}


	private String cust_name;
	private String mno;
	private String email;
	private String add;
	
	
	Customer(int cust_id,String cust_name,String mno,String email, String add){
		this.cust_id=cust_id;
		this.cust_name=cust_name;
		this.mno=mno;
		this.email=email;
		this.add=add;
	}
	
	public void displaycust() {
		  System.out.println("Customer Details");

	        System.out.println("Customer ID: " + cust_id);
	        System.out.println("Customer Name: " + cust_name);
	        System.out.println("Mobile Number: " + mno);
	        System.out.println("Email: " + email);
	        System.out.println("Address: " + add);
	}

}
