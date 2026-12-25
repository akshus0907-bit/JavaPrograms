package org.techhub.SpringJDBC;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class PreparedStatementApplication {

	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(UsingPraperedStatement.class);
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		System.out.println("enter name and salary of employee");
		String name=in.nextLine();
		int salary=in.nextInt();
		
		EmpParam stmt=new EmpParam();
		stmt.setName(name);
		stmt.setSalary(salary);
		int value=template.update("insert into sjdbcemp values('0',?,?)",stmt);
		if(value>0) {
			System.out.println("record save sucessfully");
		}
		else {
			System.out.println("not save");
		}
	}
}
