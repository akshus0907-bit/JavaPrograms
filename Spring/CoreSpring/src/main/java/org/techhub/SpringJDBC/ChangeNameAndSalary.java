package org.techhub.SpringJDBC;

import java.sql.PreparedStatement;
import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class ChangeNameAndSalary {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(ByUsingAnnotation.class);
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		System.out.println("enter employee name");
		String empname=in.nextLine();
		System.out.println("enter employee salary");
		int salary=in.nextInt();
		System.out.println("enter id");
		int empid=in.nextInt();
		int value=template.update("update sjdbcemp set empname=?,salary=? where empid=?",(PreparedStatement ps)->{
			ps.setString(1,empname);
			ps.setInt(2,salary);
			ps.setInt(3,empid);
			
		});
		if(value>0) {
			System.out.println("recored update successfully");
		}
		else {
			System.out.println("some problem is there");
		}
		
	}

}
