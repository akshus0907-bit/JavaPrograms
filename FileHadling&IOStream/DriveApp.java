import java.io.*;
public class DriveApp{
public static void main(String[]args){
File f[]=File.listRoots();
for(int i=0;i<f.length;i++){
System.out.println(f[i]);
    }
   }
}