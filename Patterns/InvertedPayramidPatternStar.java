/*Q10. Write a java program to print this pattern. 
   
  *  *  *  *  *  *  *  *  * 
     *  *  *  *  *  *  * 
       *   *  *  *  * 
          *  *  * 
             * 
	*/
	
	public class InvertedPayramidPatternStar{
		public static void main(String[]args){
			for(int i=1;i<=5;i++){
				for(int j=1;j<=2*i;j++){
					System.out.print("  ");
				}
				for(int k=9;k>=2*i-1;k=k-2){
					System.out.print("* ");
				}
				System.out.println();
			}
		}
	}