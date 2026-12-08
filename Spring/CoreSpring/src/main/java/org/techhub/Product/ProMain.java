package org.techhub.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ProMain {
	public static void main(String[]args) {
		ApplicationContext context =
                new ClassPathXmlApplicationContext("Pro.xml");
		
		
		Product p=(Product) context.getBean("p");
		
		p.display();
		p.calculate();
	}

}
