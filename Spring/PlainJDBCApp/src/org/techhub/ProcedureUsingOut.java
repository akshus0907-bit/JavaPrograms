package org.techhub;
import java.sql.*;



public class ProcedureUsingOut {
	public static void main(String[]args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/akshdb","root","root");
		if(con!=null) {
			System.out.println("connected");
			CallableStatement stmt =
				    con.prepareCall("{call getEmployeeSalaryById(?,?)}");
			
			stmt.setInt(1, 4);
			stmt.registerOutParameter(2, Types.DECIMAL);
			boolean result=stmt.execute();
			int salary=stmt.getInt(2);
			stmt.close();
			con.close();
			
		}
		else {
			System.out.println("not connected");
		}
		
	}

}
