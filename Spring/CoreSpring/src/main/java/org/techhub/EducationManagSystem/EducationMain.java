package org.techhub.EducationManagSystem;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EducationMain {
	public static void main(String[]args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(EducationConfig.class);
		
		EducationController controller=context.getBean(EducationController.class);
		
		controller.showEdu();
		context.close();
		
		
	}

}







