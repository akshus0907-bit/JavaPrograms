/*Assignment 18: Find Maximum and Minimum Numbers
Description:
Create a list of integers and identify the maximum and minimum values.
Requirements:
•	Use max().
•	Use min().
•	Handle the result using Optional.
Input:
[45, 12, 89, 34, 67, 10, 100]
Expected Output:
Maximum Number: 100
Minimum Number: 10*/
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class MinMax{
	public static void main(String[]args){
		List<Integer>list=List.of(45, 12, 89, 34, 67, 10, 100);
		Stream<Integer>s=list.stream();
		Stream<Integer>s2=s.max();
		Consumer<Integer>c=new Consumer<Integer>(){
			public void accept(Integer val){
				System.out.println(val);
			}
		};
		s2.forEach(c);
	}
}
