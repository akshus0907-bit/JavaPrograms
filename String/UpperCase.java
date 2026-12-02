//Convert uppercase to lowercase

public class UpperCase{
	public static void main(String[]args){
		String s="AKSHATA";
	 for(int i=0;i<s.length();i++)
	 {
	char ch=s.charAt(i);
		if(ch>='A' && ch<='Z'){
			ch=(char)(ch+32);
		}
	 
	  System.out.println(ch);
	 }
}
}