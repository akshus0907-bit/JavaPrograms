/*Q52. Write a java program to print this pattern. 
 
 1 0 0 0 1 
 0 1 0 1 0 
 0 0 1 0 0 
 0 1 0 1 0 
 1 0 0 0 1
 */
 
 public class OneAndZeroSquare{
	 public static void main(String[]args){
		for(int i=1;i<=5;i++){
			for(int j=1;j<=5;j++){
				if(i==j || i+j==6){
					System.out.print("1");
				}
				else{
					System.out.print("0");
				}
			}
			System.out.println();
		}
	 }
 }