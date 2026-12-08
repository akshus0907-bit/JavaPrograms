
/*Assignment 4: Bank Account Management System
Problem Statement: Develop a Bank Account Management System using a single POJO class named
BankAccount.
Description:
Create a BankAccount class with the following properties:
1. Account Number
2. Account Holder Name
3. Bank Name
4. Account Type
5. Account Balance
Requirements:
Declare all properties as private.
Create setter methods to inject account information.
Create a method to display account details.
Create a method to check whether the account balance is greater than ₹10,000.
Create an object of the BankAccount class.
Inject all values using setter methods.
Display account details and balance status.
Expected Output:

Account Number: 123456789
Account Holder: Priya Deshmukh
Bank Name: SBI
Account Type: Savings
Account Balance: 25000
Balance Status: Sufficient Balance*/



package org.techhub.Bank;

public class Bank {
	private int accno;
	private String name;
	private String acctype;
	private int balance;
	public int getAccno() {
		return accno;
	}
	public void setAccno(int accno) {
		this.accno = accno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAcctype() {
		return acctype;
	}
	public void setAcctype(String acctype) {
		this.acctype = acctype;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	

}
