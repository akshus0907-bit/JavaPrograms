//Print duplicate characters

public class PrintDuplicate{
	public static void main(String[]args){
		String s="swiss";
		boolean visitied[]=new boolean[s.length()];
		for(int i=0;i<s.length();i++){
			if(visitied[i]){
				continue;
			}
			int count=0;
			for(int j=0;j<s.length();j++)
			
			if(s.charAt(i)==s.charAt(j)){
				
				count++;
				visitied[j]=true;
				
			}
			if(count>1){
				System.out.println(s.charAt(i));
			}
		}
	}
}