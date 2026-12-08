//reverse number using recursion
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
}
public class ReverseNumberRecursion{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter number");
		int no=in.nextInt();
		int result=Demo.reverse(no,0);
		System.out.println(result);
	}
}