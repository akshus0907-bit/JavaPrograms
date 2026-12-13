/*Q39. Write a java program to print this pattern. 
 
 5 * 5 * 5 
 4 * 4 * 
 3 * 3 
 2 * 
 1
 */
 
 public class InvertedRightAngleNumbers{
	 public static void main(String[]args){
		 for(int i=1;i<=5;i++){
			 for(int j=5;j>=i;j--){
				 if(j%2==0){
					 System.out.print("* ");
				 }
				 else{
					 System.out.print((6-i)+" ");
				 }
			 }
			 System.out.println();
		 }
	 }
 }