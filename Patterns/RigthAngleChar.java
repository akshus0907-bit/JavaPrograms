/*Q63. Write a java program to print this pattern. 
A 
B B 
C C C  
D D D D 
E E E E E
*/

public class RigthAngleChar{
	
		public static void main(String[]args){
			for(int i=5;i>0;i--){
				for(int j=1;j<=i;j++){
					System.out.print((char)(64+i));
				}
				System.out.println();
			}
			
		}
	}

 