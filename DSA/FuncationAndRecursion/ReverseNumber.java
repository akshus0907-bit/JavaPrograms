//Write a function to reverse a number.
import java.util.*;
class Demo{
	public static int reverse(int no){
		int rev=0;
		while(no>0){
		int rem=no%10;
		rev=(rev*10)+rem;
		no=no/10;
	}
	return rev;
	}
}
public class ReverseNumber{
	public static void main(String[]args){
		Scanner in =new Scanner(System.in);
		System.out.println("enter number");
		int n=in.nextInt();
		
		int result=Demo.reverse(n);
		System.out.println(result);
		
	}
}