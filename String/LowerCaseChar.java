//Convert uppercase to lowercase

public class LowerCaseChar{
	public static void main(String[]args){
		String s="akshata";
		
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z'){
				ch=(char)(ch-32);
			}
		
		System.out.println(ch);
		}
	}
}