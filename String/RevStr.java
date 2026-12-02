//1	Reverse a string

public class RevStr{
	public static void main(String[]args){
		String s="java";
		
		char ch[]=s.toCharArray();
		int start=0;
		int end=s.length()-1;
		while(start<end){
			char temp=ch[start];
			ch[start]=ch[end];
			ch[end]=temp;
			
			start++;
			end--;
		}
		System.out.println(ch);
		}
	}
