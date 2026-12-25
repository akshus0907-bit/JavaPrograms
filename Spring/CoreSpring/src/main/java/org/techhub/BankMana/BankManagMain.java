package org.techhub.BankMana;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BankManagMain {
public static void main(String[]args) {
	AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(PaymentConfigApp.class);
	
	PaymentController controller=context.getBean(PaymentController.class);
	controller.showPayment();
	context.close();
}
}


