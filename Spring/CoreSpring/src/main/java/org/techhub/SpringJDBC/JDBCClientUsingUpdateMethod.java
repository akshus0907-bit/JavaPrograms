package org.techhub.SpringJDBC;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Scanner;

public class JDBCClientUsingUpdateMethod {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(UsingUpdateMethod.class);
		JdbcTemplate template=(JdbcTemplate)context.getBean("Template");
		System.out.println( "enter name and salary of employee");
		String name=in.nextLine();
		int salary=in.nextInt();
		
		int value=template.update(("insert into sjdbcemp values('0',?,?)"),new Object[] {name,salary});
		if(value>0) {
			System.out.println( " recored save successfully");
		}
		else {
			System.out.println( "recored not save");
		}
		
		
		
	}

}
