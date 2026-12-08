//Write a function to check whether a number is even or odd.

import java.util.*;
class Demo{
	public static void EvenOdd(int no){
		if(no%2==0){
			System.out.println("even number");
		}
		else{
			System.out.println("odd number");
		}
	}
}
public class CheckEvenOdd{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter number");
		int n=in.nextInt();
		Demo.EvenOdd(n);
	}
}