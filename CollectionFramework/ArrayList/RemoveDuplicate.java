//remove duplicat from arraylist

import java.util.*;
public class RemoveDuplicate{
	public static void main(String[]args){
		ArrayList<Integer>al=new ArrayList<Integer>();
		
		al.add(20);
		al.add(10);
		al.add(20);
		al.add(30);
		
		ArrayList<Integer>a=new ArrayList<Integer>();
		
			Iterator<Integer>it=al.iterator();
			while(it.hasNext()){
				int value=it.next();
				if(!a.contains(value)){
					a.add(value);
				}
				else{
					it.remove();
				}
			}
			System.out.println(al);
	}
}