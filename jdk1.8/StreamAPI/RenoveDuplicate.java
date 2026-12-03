/*Assignment 12: Remove Duplicate Elements
Description:
Create a list containing duplicate numbers and remove all duplicate occurrences while retaining only distinct values.
Requirements:
•	Use distinct().
•	Preserve the encounter order.
•	Collect the result into a new list.
Input:
[10, 20, 10, 30, 20, 40, 50, 30]
Expected Output:
[10, 20, 30, 40, 50]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class RenoveDuplicate{
	public static void main(String[]args){
		List<Integer>list=List.of(10, 20, 10, 30, 20, 40, 50, 30);
		Stream<Integer>s=list.stream();
		Stream<Integer>s2=s.distinct();
		Consumer<Integer>c=new Consumer<Integer>(){
			public void accept(Integer val){
				System.out.println(val);
			}
		};
		s2.forEach(c);
	}
}
