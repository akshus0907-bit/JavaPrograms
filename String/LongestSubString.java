//find longest substring with out reperating char
class LongestSubString{
	public static void main(String[]args){
		String s="abcabcabc";
		String longest="";
		for(int i=0;i<s.length();i++){
			String temp="";
			for(int j=i;j<s.length();j++){
				char ch=s.charAt(j);
				boolean found=false;
				
				for(int k=0;k<temp.length();k++){
					if(s.charAt(k)==ch){
						found=true;
						break;
					}
				}
				if(found){
					break;
				}
				temp=temp+ch;
			}
			if(temp.length()>longest.length()){
				longest=temp;
			}
		}
		System.out.println(longest);
		System.out.println(longest.length());
	}
}