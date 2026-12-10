package org.techhub.Hospital;
import org.springframework.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class HospMain {
	public static void main(String[]args) {
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("Host.xml");
		
		Patient t=context.getBean("patient",Patient.class);
		Doctor d=context.getBean("doctor", Doctor.class);
		
		Appointment a=context.getBean("appointment",Appointment.class);
		
		
		a.displayApp();
		
		
	}

}
