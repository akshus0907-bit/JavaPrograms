//Write a function to check whether a number is palindrome.

import java.util.*;
class Demo{
	public static void  checkPal(int no){
		int temp=no;
		
		 int rev=0;
		while(no>0){
		int rem=no%10;
		 rev=(rev*10)+rem;
		no=no/10;
		}
		if(temp==rev){
			System.out.println("palindrome ");
		}
		else{
			System.out.println("not palindrome");
		}
	}
}
public class CheckPalindrome{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter number");
		int n=in.nextInt();
		Demo.checkPal(n);
	}
}