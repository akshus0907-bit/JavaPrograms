package org.techhub.SpringJDBC;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class JDBCClientApplication {
	public static void main(String[]args) {
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("Tests.xml");
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		template.execute("insert into sjdbcemp value(0,'abc',1000)");
		System.out.println("record save successfully");
		
	}

}
