/*Q45. Write a java program to print this pattern. 
 
 1 
 2 3 
 4   5 
 6      7 
 8 9 10 11 12
 */
 
 public class AngleWithMiddelSpace{
	 public static void main(String[]args){
		 int num=1;
		 for(int i=1;i<=5;i++){
			 for(int j=1;j<=5;j++){
				 if(i==j||i==5||j==1){
					 System.out.print(num+" ");
					 num++;
				 }
				 else{
					 System.out.print("  ");
				 }
			 }
			 System.out.println();
		 }
	 }
 }