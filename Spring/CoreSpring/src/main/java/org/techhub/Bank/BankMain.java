package org.techhub.Bank;

import org.springframework.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BankMain {
	public static void main(String[]args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("bank.xml");
		
		Bank b=(Bank) context.getBean("b");
		
	}

}
