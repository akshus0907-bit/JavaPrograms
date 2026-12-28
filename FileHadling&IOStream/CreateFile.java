//create file 
import java.io.*;
public class CreateFile{
	public static void main(String[]args)throws Exception{
		File f=new File("C:\\java program giri's\\FileHadling&IOStream\\janfebmarch.txt");
		boolean b=f.createNewFile();
		if(b){
			System.out.println("file created successfully");
			
		}
		else{
			System.out.println("some probelm is there");
		}
		
	}
}