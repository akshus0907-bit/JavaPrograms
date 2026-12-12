/*Q12. Write a java program to print this pattern. 
 
 # #  # # # 
 * * * * 
 # # # 
 * * 
 # 
 */
 
 public class StarAndHashPatter{
	 public static void main(String[]args){
		 for(int i=1;i<=5;i++){
			 for(int j=1;j<=5-i+1;j++){
				 if(i%2==0){
				 System.out.print("#  ");
			 }
			 else{
				 System.out.print("* ");
			 }
			 
		 }
		 System.out.println();
		 
	 
	 }
 }
 }