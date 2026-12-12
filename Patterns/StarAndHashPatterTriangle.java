/*Q23. Write a java program to print this pattern. 
 
 # 
 # * 
 # * # 
 # * # * 
 # * # * # 
 # * # * 
 # * #  
 # * 
 #
 
 */
 
 public class StarAndHashPatterTriangle{
	 public static void main(String[]args){
		 for(int i=1;i<=9;i++){
			int n;
			 if(i<=9){
				 n=i;
			 }
			 else{
				 n=10-i;
			 }
			 for(int j=1;j<=i;j++){
				 if(j==2 || j==4){
					 System.out.print("* ");
				 }
				 else{
					 System.out.print("# ");
				 }
			 }
			 System.out.println();
		 }
	 }
 }