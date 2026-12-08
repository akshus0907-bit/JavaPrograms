//Write a function to calculate the sum of digits.
import java.util.*;
class Demo{
	public static int sum(int n){
		int sum=0;
		while(n>0){
		int rem=n%10;
		sum=sum+rem;
		n=n/10;
		
	}
	return sum;
}
}
public  class SumOfDigits{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("Enter number");
		int no=in.nextInt();
		
		int result=Demo.sum(no);
		System.out.println(result);
	}
}