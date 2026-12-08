//Write a function to add two numbers and return the result.

import java.util.*;
class Demo{
	public static void  Add(int a,int b){
		 System.out.println(a+b);
	}
}
public class AddNumber{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter two number");
		int x=in.nextInt();
		int y=in.nextInt();
		
		Demo.Add(x,y);
	}
}