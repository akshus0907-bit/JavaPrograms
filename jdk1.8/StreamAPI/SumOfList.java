/*Assignment 17: Calculate the Sum of All Numbers
Description:
Create a list of integers and calculate the sum of all elements using the Stream API.
Requirements:
•	Use mapToInt().
•	Use sum().
•	Display the total sum.
Input:
[10, 20, 30, 40, 50]
Expected Output:
Total Sum: 150*/

import java.util.function.*;
import java.util.*;
import java.util.stream.*;
public class SumOfList{
	public static void main(String[]args){
		List<Integer>list=List.of(10, 20, 30, 40, 50);
		Stream<Integer>s1=list.stream();
		
		ToIntFunction<Integer>f=new ToIntFunction<Integer>(){
			public int applyAsInt(Integer val){
				return val;
			}
		};
		IntStream s2=s1.mapToInt(f);
		int sum=s2.sum();
		System.out.println(sum);
	}
}
