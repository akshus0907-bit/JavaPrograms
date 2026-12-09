//rotate array from n position

public class RotateArray{
	public static void main(String[]args){
		int a[]={ 0, 3, 6, 9, 12, 14, 18, 20, 22, 25, 27};
		int n=4;
		int size=a.length;
		for(int i=1;i<=n;i++){
			int first=a[0];
			for(int j=0;j<size-1;j++){
				a[j]=a[j+1];
				
			}
			a[size-1]=first;
		}
		System.out.println("rotated array");
		for(int i=0;i<a.length;i++){
			System.out.println(a[i]);
		}
	}
}