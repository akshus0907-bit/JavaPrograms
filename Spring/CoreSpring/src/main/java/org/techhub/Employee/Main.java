package org.techhub.Employee;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Main {
	
	public static void main(String[]args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("Emp.xml");
		
		Employee e=(Employee)context.getBean("e");
		e.display();
	}
}













