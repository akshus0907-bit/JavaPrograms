/*Q65. Write a java program to print this pattern. 
 
          A 
        B A 
      C B A 
    D C B A 
  E D C B A
  */
  
  public class CharRigthAngle{
	  public static void main(String[]args){
		  for(int i=1;i<=5;i++){
			  for(int j=1;j<=2*(5-i);j++){
				  System.out.print(" ");
			  }
			  for(int k=1;k<=i;k++){
				  System.out.print((char)(64+i-k+1)+" ");
			  }
			  System.out.println();
		  }
		  
	  }
  }