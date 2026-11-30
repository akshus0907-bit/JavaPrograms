//remove digit from string

import java.util.*;
public class RemoveDigit{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter string");
		String s=in.nextLine();
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if(ch<'0'||ch>'9'){
				System.out.print(ch);
			}
		}
	}
}