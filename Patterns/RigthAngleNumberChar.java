/*Q69. Write a java program to print this pattern. 
 
 1 
 A B 
 1 2 3 
 A B C D 
 1 2 3 4 5 
 */
 public class RigthAngleNumberChar{
	 public static void main(String[]args){
		 for(int i=1;i<=5;i++){
			 for(int j=1;j<=i;j++){
				 if(i%2==0){
					 System.out.print((char)(64+j)+" ");
				 }
				 else{
					 System.out.print(j+" ");
				 }
				 
			 }
			 System.out.println();
		 }
	 }
 }