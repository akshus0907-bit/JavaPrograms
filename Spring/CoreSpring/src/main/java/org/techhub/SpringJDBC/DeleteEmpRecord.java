package org.techhub.SpringJDBC;
import java.sql.PreparedStatement;

import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class DeleteEmpRecord {
	
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(ByUsingAnnotation.class);
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		System.out.println("enter employee id");
		int empid=in.nextInt();
		int value=template.update("delete from sjdbcemp where empid=?",(PreparedStatement ps)->{
			ps.setInt(1,empid);
			
		});
		if(value>0) {
			System.out.println("Record deleted Successfully");
		}
		else {
			System.out.println("some problem is there");
		}
	}

}
