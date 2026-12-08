//Write a function to count the digits in a number.
import java.util.*;
class Demo{
	public static int countDigit(int n){
		int count=0;
		while(n>0){
			n=n/10;
			count++;
		}
		return count;
	}
}
public class CountDigit{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter number");
		int no=in.nextInt();
		int result=Demo.countDigit(no);
		System.out.println(result);
	}
}