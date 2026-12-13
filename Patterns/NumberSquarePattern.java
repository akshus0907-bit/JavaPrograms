/*Q32. Write a java program to print this pattern. 
 
 1 2 3 4 5 
 1 2 3 4 5 
 1 2 3 4 5 
 1 2 3 4 5 
 1 2 3 4 5 
 */
 
 public class NumberSquarePattern{
	 public static void main(String[]args){
		 int num=1;
		 for(int i=1;i<=5;i++){
			 for(int j=1;j<=5;j++){
				 System.out.print(i+" ");

			 }
			 System.out.println();
		 }
	 }
	 
 }