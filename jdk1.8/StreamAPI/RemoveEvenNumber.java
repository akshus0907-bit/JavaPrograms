/*Assignment 11: Remove All Even Numbers
Description:
Create a list of integers and generate a new list containing only odd numbers. This effectively removes all even numbers from the resulting list.
Requirements:
•	Use filter().
•	Exclude even numbers.
•	Store the result in a new list.
Input:
[10, 15, 20, 25, 30, 35, 40, 45]
Expected Output:
[15, 25, 35, 45]*/

import java.util.function.*;
import java.util.stream.*;
import java.util.*;
public class RemoveEvenNumber{
	public static void main(String[]args){
		List<Integer>list=List.of(10, 15, 20, 25, 30, 35, 40, 45);
		Stream<Integer>s1=list.stream();
		Predicate<Integer>p=new Predicate<Integer>(){
			public boolean test(Integer val){
				return val%2!=0;
			}
		};
		Stream <Integer>s2=s1.filter(p);
		Consumer<Integer>c=new Consumer<Integer>(){
			public void accept(Integer value){
				System.out.println(value);
			}
		};
		s2.forEach(c);
	}
}
