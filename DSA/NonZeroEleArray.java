//display non zero value in array

public class NonZeroEleArray{
	public static void main(String[]args){
		int a[]={10,0,20,0};
		
		for(int i=0;i<a.length;i++){
			if(a[i]!=0){
				System.out.println(a[i]);
			}
		}
	}
}