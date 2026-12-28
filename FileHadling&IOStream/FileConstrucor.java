//file constructor

import java.io.*;
public class FileConstrucor{
	public static void main(String[]args) throws Exception{
		File f=new File("janwebmarch");
		FileWriter fw=new FileWriter(f);
		fw.write("java programming");
		fw.close();
		System.out.println("Data written sucssfull");
	}
}