//reverse the words

import java.util.*;
public class ReverseWord{
	public static void main(String[]args){
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter string");
		String s=in.nextLine();
		int end=s.length();
		for(int i=s.length()-1;i>=0;i--){
			if( i==0 ||s.charAt(i-1)==' ' ){
				for(int j=i;j<end;j++){
					System.out.print(s.charAt(j));
					
				}
			
			System.out.print(" ");
			end=(i-1);
		}
		}
		
	}
}