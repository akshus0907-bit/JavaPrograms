//Write a function to check whether a number is perfect.
import java.util.*;
class Demo{
	public static boolean perfect(int n){
		int sum=0;
		for(int i=1;i<n;i++){
			if(n%i==0){
				sum=sum+i;
			}
		}
		if(sum==n){
			return true;
		}
		else{
			return false;
		}
		}
}
public class PerfectNumber{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter number");
		int no=in.nextInt();
		boolean result=Demo.perfect(no);
		System.out.println(result);
	}
}