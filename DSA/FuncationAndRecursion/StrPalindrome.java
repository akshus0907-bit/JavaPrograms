//Write a function to check whether a string is palindrome.
import java.util.*;
class Demo{
	public static boolean palindromeCheck(String s){
		boolean flag=true;
		int start=0;
		int end=s.length()-1;
		for(int i=0;i<s.length();i++){
			
			if(s.charAt(start)!=s.charAt(end)){
				flag=false;
				break;
			
			}
		}
		return flag;
		
	}
}
public class StrPalindrome{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter string");
		String str=in.nextLine();
		
		boolean result=Demo.palindromeCheck(str);
		if(result){
			System.out.println("palindrome");
			
		}
		else{
			System.out.println("not palindrome");
		}
	}
}