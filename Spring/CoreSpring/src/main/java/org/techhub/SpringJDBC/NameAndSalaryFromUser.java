package org.techhub.SpringJDBC;

import java.util.*;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class NameAndSalaryFromUser {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(InputFromUser.class);
		
		JdbcTemplate template=(JdbcTemplate)context.getBean("Template");
		System.out.println("enter name and salary of employee");
		String empname=in.nextLine();
		int salary=in.nextInt();
		template.execute("insert into sjdbcemp values(0,empname,salary)");
		System.out.println("record save sucssfully");
		
	}

}
