//remove sapce from word

import java.util.*;
public class RemoveSpace{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter string");
		String s=in.nextLine();
		
		for(int i=0;i<s.length();i++){
			if(s.charAt(i)!=' '){
				System.out.print(s.charAt(i));
			}
		}
	}
}