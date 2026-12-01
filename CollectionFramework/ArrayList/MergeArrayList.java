//Merge Two Sorted ArrayLists
import java.util.*;
public class MergeArrayList{
	public static void main(String[]args){
		ArrayList<Integer>al=new ArrayList<>();
		al.add(1);
		al.add(3);
		al.add(5);
		
		ArrayList<Integer>a=new ArrayList<Integer>();
		a.add(2);
		a.add(4);
		a.add(6);
		
		ArrayList<Integer>ali=new ArrayList<Integer>();
		
		Iterator<Integer>it=al.iterator();
		while(it.hasNext()){
			int value=it.next();
			ali.add(value);
		}
		Iterator<Integer>itl=a.iterator();
		while(itl.hasNext()){
			int val=itl.next();
			ali.add(val);
		}
		
		for(int i=0;i<ali.size();i++){
			for(int j=i+1;j<ali.size();j++){
				if(ali.get(i)>ali.get(j)){
					 int temp = ali.get(i);

                    ali.set(i, ali.get(j));

                    ali.set(j, temp);
				}
			}
		}
				System.out.println(ali);
			
		}
		
		
		
	}
