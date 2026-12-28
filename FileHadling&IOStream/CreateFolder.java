//cretae folder
import java.io.*;
public class CreateFolder{
	public static void main(String[]args){
		File f=new File("janfebmarch");
		if(f.exists()){
			System.out.println("folder already present");
		}
		else{
			boolean b=f.mkdir();
			if(b){
				System.out.println("folder created");
				
			}
			else{
				System.out.println("folder not cretaed");
			}
		}
	}
}