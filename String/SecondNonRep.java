//find second not repaerting char in string 
public class SecondNonRep{
	public static void main(String[]args){
		String s="programming";
		
		int count=0;
		
		
		for(int i=0;i<s.length();i++){
			int fre=0;
			for(int j=0;j<s.length();j++){
				if(s.charAt(i)==s.charAt(j)){
					fre++;
				}
				
			}
			if(fre==1){
				count++;
				if(count==2){
					System.out.println(s.charAt(i));
				}
			}
		}
	}
}