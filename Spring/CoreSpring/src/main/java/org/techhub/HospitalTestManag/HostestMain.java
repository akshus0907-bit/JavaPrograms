package org.techhub.HospitalTestManag;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class HostestMain {
	public static void main(String[]args) {
		ClassPathXmlApplicationContext context=new  ClassPathXmlApplicationContext("MedcTest.xml");
		
		MedicalTest m=(MedicalTest)context.getBean("m",MedicalTest.class);
		m.displaymec();
	}

}
