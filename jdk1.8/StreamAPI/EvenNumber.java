/*Assignment 1: Find Even Numbers Using Stream API
Description:
Create a list of integers and use the Stream API to filter all even numbers from the list.
Requirements:
•	Use filter().
•	Identify numbers divisible by 2.
•	Collect the result into a new list.
Input:
[10, 15, 20, 25, 30, 35, 40, 45]
Expected Output:
[10, 20, 30, 40]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class EvenNumber{
	public static void main(String[]ars){
	List<Integer>list=List.of(10,12,23,15,16);
	Stream<Integer>s1=list.stream();
	Predicate<Integer>p=new Predicate<Integer>(){
		public boolean test(Integer value){
			return value%2==0;
		}
		
	};
	Stream<Integer>s2=s1.filter(p);
	Consumer<Integer>c=new Consumer<Integer>(){
		public void accept(Integer value){
			System.out.println(value);
		}
	};
	
	s2.forEach(c);
	}
}

