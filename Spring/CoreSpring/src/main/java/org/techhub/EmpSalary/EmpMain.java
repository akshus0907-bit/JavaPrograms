package org.techhub.EmpSalary;

import org.springframework.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmpMain {
	public static void main(String[]args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("Empl.xml");
		
		Employee e=context.getBean("employee",Employee.class);
		
		e.display();
		
		
	}

}
