package org.techhub;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertEmployee {
	public static void main(String[]args)throws Exception {
	com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
	DriverManager.registerDriver(d);
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/akshdb", "root","root");
	if(con!=null) {
		System.out.println("connection sucessfully");
		Statement stmt=con.createStatement();
		int value=stmt.executeUpdate("insert into employee values(10001,'ram','java',1000,'pune',23)");
		if(value>0) {
			System.out.println("record save sucussfully ");
		}
		else {
			System.out.println("record not save");
		}
				
		}
	else {
		System.out.println("connectio is fail");
	}
	}
	
	
	
	

	}
