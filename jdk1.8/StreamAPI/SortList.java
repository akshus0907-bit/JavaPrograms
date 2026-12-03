/*Assignment 6: Sort Numbers in Ascending Order
Description:
Create a list of integers and sort all elements in ascending order using the Stream API.
Requirements:
•	Use sorted().
•	Collect the sorted elements into a new list.
•	Do not modify the original list.
Input:
[50, 10, 40, 20, 30]
Expected Output:
[10, 20, 30, 40, 50]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SortList{
	public static void main(String[]args){
		List<Integer>list=List.of(50, 10, 40, 20, 30);
		Stream <Integer>s=list.stream();
		Stream<Integer>s2=s.sorted();
		Consumer<Integer>c=new Consumer<Integer>(){
			public void accept(Integer val){
				System.out.println(val);
			}
		};
		s2.forEach(c);
	}
}
