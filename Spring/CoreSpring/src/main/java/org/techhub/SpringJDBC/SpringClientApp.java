
package org.techhub.SpringJDBC;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class SpringClientApp {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
            new ClassPathXmlApplicationContext("Springjdbc.xml");

        JdbcTemplate template =
            (JdbcTemplate) context.getBean("template");

        template.execute(
            "insert into emp values(0,'abc',1000)"
        );

        System.out.println("Record saved successfully");

        context.close();
    }
}
