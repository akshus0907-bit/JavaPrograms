/*Q8. Write a java program to print this pattern. 
 
# 
# * 
# * # 
# * # * 
# * # * #
*/

public class RigthAngleStarAndHash{
	public static void main(String[]args){
		for(int i=1;i<=5;i++){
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
