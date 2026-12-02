//Count words in sentence

public class CountWords{
	public static void main(String[]args){
		String s="java is a easy ";
		int count=0;
		for(int i=0;i<s.length();i++){
			
			if(s.charAt(i)!=' ' && i==0 ||s.charAt(i-1)==' '){
				count++;
			}
		}
		
		System.out.println("word in sentance = "+count);
		
	}
}