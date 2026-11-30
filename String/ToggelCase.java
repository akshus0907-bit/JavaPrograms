/*Toggle Case of Each Character
Input: Java Programming

Output: jAVA pROGRAMMING*/

import java.util.*;
public class ToggelCase{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter string");
		String s=in.nextLine();
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if(ch>='A'||ch<='Z'){
				 ch=(char)(ch+32);
			}
			else if(ch>='a'||ch<='z'){
				ch=(char)(ch-32);
			}
			System.out.println(ch);
			
		}
		
	}
}