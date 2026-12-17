/* Remove Duplicate Elements
Problem Statement: Given a Vector containing integer elements, remove all duplicate elements while maintaining the original insertion order.
Input:
10 20 30 10 40 20 50
Output:
10 20 30 40 50
Constraint: Do not change the original order of unique elements.*/
import java.util.*;
public class RemoveDuplicateVector{
	public static void main(String[]args){
		Vector<Integer> v=new Vector<>();
		v.add(10);
		v.add(20);
		v.add(10);
		
		Vector<Integer>list=new Vector<>();
		for(int i=1;i<v.size();i++){
			int num=v.get(i);
			if(!list.contains(num)){
				list.add(num);
			}
		}
		System.out.println(list);
	}
}
