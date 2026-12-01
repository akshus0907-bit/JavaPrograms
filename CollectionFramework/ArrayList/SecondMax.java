//find second max using arrylist[12, 45, 67, 45, 89, 89]
import java.util.*;
public class SecondMax{
	public static void main(String[]args){
		ArrayList<Integer>al=new ArrayList<Integer>();
		al.add(12);
		al.add(45);
		al.add(67);
		al.add(45);
		al.add(89);
		al.add(89);
		
		Iterator <Integer>it=al.iterator();
		int max=0;
		int smax=0;
		while(it.hasNext()){
			int value=it.next();
				if(value>max){
					
					smax=max;
					max=value;
				}
				else if(value>smax && value!=max){
					smax=value;
					
				}
				}
				System.out.println(smax);
	}
}