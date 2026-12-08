//check palindrome  number using recursion
import java.util.*;
class Demo{
	public static int reverse(int n,int rev){
	
		if(n==0){
			return rev;
		}
		
		int temp=n;
		int rem=n%10;
		rev=(rev*10)+rem;
		
		
		return reverse(n/10,rev);
	}
	

public static boolean palindrome(int n){
	int temp=n;
	int rev=reverse(n,0);
	if(temp==rev){
		return true;
	}
	else{
		return false;
	}
	}
}
	

public class PalindromeResursion{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter number");
		int no=in.nextInt();
		boolean result=Demo.palindrome(no);
		if(result){
		System.out.println("palindrome");
	}
	else{
		System.out.println("not palindrome");
	}
}
}