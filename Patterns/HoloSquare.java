/*Q2. Write a java program to print this pattern. 
 
 * * * * * 
 *       * 
 *       * 
 *       * 
 * * * * *
 */
 
 public class HoloSquare{
	 public static void main(String[]args){
		 for(int i = 0; i < 5; i++) {

            for(int j = 0; j < 5; j++) {

                if(i == 0 || i == 4 || j == 0 || j == 4) {
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
			System.out.println();
			
		 }
	 }
 }
 