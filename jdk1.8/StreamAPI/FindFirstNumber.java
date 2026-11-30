/*Assignment 4: Find the First Number Greater Than 100
Description:
Create a list of integers and identify the first number greater than 100.
Requirements:
•	Use filter().
•	Use findFirst().
•	Handle the result using Optional.
Input:
[25, 45, 120, 150, 80, 200]
Expected Output:
First Number Greater Than 100: 120*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class FindFirstNumber{
	public static void main(String[]args){
		List<Integer>list=List.of(25,45,120,150,80,200);
		
		Stream<Integer>s=list.stream();
		Predicate<Integer>p=new Predicate<Integer>(){
			public boolean test(Integer val){
				return val>100;
			}
		};
		Stream<Integer>s2=s.filter(p);
		Optional<Integer>result=s2.findFirst();
		
		if(result.isPresent()){
			System.out.println("number is found grater than 100="+result.get());
		}
		else{
			System.out.println("number  not found");
		}
	}
}
