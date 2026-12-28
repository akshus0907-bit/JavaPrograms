package org.techhub.SpringJDBC;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
public class SelectDatabaseTable {
	public static void main(String[] args) {
		Scanner xyz = new Scanner(System.in);
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ByUsingAnnotation.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
		
		 List<Employee> list = template.query(
		            "select * from sjdbcemp",
		            (ResultSet rs, int rowNum) ->

		                new Employee(
		                    rs.getInt(1),
		                    rs.getString(2),
		                    rs.getInt(3)
		                )
		        );
list.forEach((e)->System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal()));
	}
}
