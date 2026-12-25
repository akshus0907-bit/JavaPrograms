package org.techhub.SpringJDBC;
import java.sql.DriverManager;
import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages= {"org.techhub.SpringJDBC"})

public class ByUsingAnnotation {
	@Bean(name= "dataSource")
	public DriverManagerDataSource getDataSource() {
	DriverManagerDataSource dataSource=new DriverManagerDataSource();
	dataSource.setUsername("root");
	dataSource.setPassword("root");
	dataSource.setUrl( "jdbc:mysql://localhost:3306/march2026");
	dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
	return dataSource;
	
}
	@Bean(name="template")
	public JdbcTemplate getTemplate() {
		return new JdbcTemplate(this.getDataSource());
	}
	
	

}
