//Check palindrome string

public class PalindromeCheck{
	public static void main(String[]args){
	  String s="madam";
	  
	  boolean flag=true;
	  
	  int start=0;
	  int end=s.length()-1;
	  
	  while(start<end){
		  if(s.charAt(start)!=s.charAt(end)){
			  flag=false;
			  break;
		  }
			  start++;
			  end--;
		  
	  }
	  if(flag){
		  System.out.println("palindrome");
	  }
	  else{
		System.out.println("not palindrome");
	  }
		 
	  }
	}
