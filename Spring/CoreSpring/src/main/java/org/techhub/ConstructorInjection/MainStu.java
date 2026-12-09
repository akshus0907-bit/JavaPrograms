package org.techhub.ConstructorInjection;

import org.springframework.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStu {
	public static void main(String[]args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("Stu.xml");
		Student s= context.getBean("Student",Student.class);
		s.display();
		
	}

}
