//Write a function to reverse a string without using built-in methods.

import java.util.*;
class Demo{
	public static String ReverseStr(String s){
		int start=0;
		int end=s.length()-1;
		char ch[]=s.toCharArray();
		while(start<end){
			char temp=ch[start];
			ch[start]=ch[end];
			ch[end]=temp;
			
			start++;
			end--;
		}
		return new String(ch);
		
	}
}
public class ReverseString{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter string");
		String str=in.nextLine();
		
		String result=Demo.ReverseStr(str);
		System.out.println(result);
	}
}