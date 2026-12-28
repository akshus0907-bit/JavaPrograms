//fetch file and folder

import java.io.*;
public class FetchFileAndFolder{
	public static void main(String[]args){
		File f=new File("janfebmarch");
		File list[]=f.listFiles();
		for(int i=0;i<list.length;i++){
			if(list[i].isFile()){
				System.out.println(list[i]);
				
			}
		}
	}
}