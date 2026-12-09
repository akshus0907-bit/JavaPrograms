package org.techhub.BankManagement;
import org.springframework.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.techhub.Bank.Bank;

public class BankAppMain {
	
	public static  void main(String[]args) {
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("custbank.xml");
		
		BankApp b=context.getBean("bank", BankApp.class);
		b.displaybank();
	}

}
