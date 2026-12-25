package org.techhub;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;

public class PreParedStatement {
	public static void main(String[]args)throws Exception{
		Scanner in=new Scanner(System.in);
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		
		DriverManager.registerDriver(d);
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/akshdb","root","root");
		
		if(con!=null) {
			System.out.println("connection sucessfully");
			
			System.out.println("Enter id,name and salary");
			int id=in.nextInt();
			in.nextLine();
			String name=in.nextLine();
			
			int salary=in.nextInt();
		PreparedStatement stmt=con.prepareStatement("insert into emp values(?,?,?)");
		stmt.setInt(1, id);
		stmt.setString(2, name);
		stmt.setInt(3, salary);
		int value=stmt.executeUpdate();
		if(value>0) {
			System.out.println("record save scussfully");
		}
		else {
			System.out.println("record not save");
		}
			
		}
		else {
			System.out.println("not conneted");
		}
		
	}

}
