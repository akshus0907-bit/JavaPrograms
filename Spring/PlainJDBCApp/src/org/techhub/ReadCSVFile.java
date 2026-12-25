package org.techhub;
import java.sql.*;
import java.io.*;

public class ReadCSVFile {
	public static void main(String[]args) throws Exception{
		FileReader fr = new FileReader(
			    "C:\\Users\\visha\\OneDrive\\Desktop\\ABC.csv"
			);
		BufferedReader br=new BufferedReader(fr);
		String data;
		int value=0;
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/akshdb","root","root");
		if(con!=null) {
			System.out.println("connected");
			br.readLine();
			while((data=br.readLine())!=null) {
				String clos[]=data.split(",");
				
				PreparedStatement stmt=con.prepareStatement("insert into emp value(?,?,?)");
				stmt.setInt(1, Integer.parseInt(clos[0]));
				stmt.setString(2, clos[1]);
				stmt.setInt(3, Integer.parseInt(clos[2]));
				value=stmt.executeUpdate();
				
			}
			if(value>0) {
				System.out.println("data save sucess..");
				
			}
			else {
				System.out.println("Data not save");
			}
		}
		else {
			System.out.println("not connected");
		}
		
		
		
	}

}
