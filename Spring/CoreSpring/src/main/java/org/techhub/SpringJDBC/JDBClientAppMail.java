package org.techhub.SpringJDBC;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class JDBClientAppMail {
	public static void main(String[]args) {
		AnnotationConfigApplicationContext context= new AnnotationConfigApplicationContext(ByUsingAnnotation.class);
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		template.execute("insert into sjdbcemp values('0','abc',1000)");
		System.out.println("record save sucessfully");
	}
	
	}


