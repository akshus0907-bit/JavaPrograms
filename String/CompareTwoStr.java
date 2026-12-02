//Compare two strings
public class CompareTwoStr{
	public static void main(String[]args){
		String s1="madam";
		String s2="madam";
		boolean flag=true;
		for(int i=0;i<s1.length();i++){

				if(s1.charAt(i)!=s2.charAt(i)){
				    flag=false;
					break;
				
			}
				
			}
			if(flag){
				System.out.println("string is equal");
			}
			else{
				System.out.println("not equal");
			}
	}
}