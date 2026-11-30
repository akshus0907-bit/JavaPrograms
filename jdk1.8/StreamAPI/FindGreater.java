/*Assignment 2: Find Numbers Greater Than a Given Number
Description:
Create a list of integers and find all numbers greater than 50 using the Stream API.
Requirements:
•	Use filter().
•	Compare each element with 50.
•	Store matching elements in a new list.
Input:
[10, 55, 60, 25, 80, 45, 90, 30]
Expected Output:
[55, 60, 80, 90]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class FindGreater{
	public static void main(String[]args){
		List<Integer>list=List.of(45,56,78,99,23,67,89);
		Stream<Integer>s=list.stream();
		
		Predicate<Integer>p=new Predicate<Integer>(){
			public boolean test(Integer val){
				return val>50;
			}
		};
		Stream <Integer>s1=s.filter(p);
		Consumer<Integer>c=new Consumer<Integer>(){
			public void accept(Integer val){
				System.out.println(val);
			}
		};
		s1.forEach(c);
		
			
		
	}
}
