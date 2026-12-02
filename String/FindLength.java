//Find length without built-in function

public class FindLength{
	public static void main(String []args){
		String s="AKSAHAT";
		char ch[]=s.toCharArray();
		int count=0;
		for(int i=0;i<ch.length;i++){
			count++;
		}
		System.out.println("length of string is="+count);
	}
}