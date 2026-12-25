package org.techhub;
import java.sql.*;

public class TestJDBCApp {
	public static void main(String[]args)throws Exception{
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/akshdb","root","root");
		if(con!=null) {
			System.out.println("Database is connected");
		}
		else {
			System.out.println("Database is not connexcted");
		}
	}
	

}
