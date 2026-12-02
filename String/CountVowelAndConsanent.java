//Count vowels and consonants

public class CountVowelAndConsanent{
	public static void main(String[]args){
		String s="javaprogramming";
		
		int vowles=0;
		int con=0;
		char ch[]=s.toCharArray();
		for(int i=0;i<s.length();i++){
		if(ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u'){
			vowles++;
		}
		else{
			con++;
		}
		}
		System.out.println(vowles+" "+con);
	}
}