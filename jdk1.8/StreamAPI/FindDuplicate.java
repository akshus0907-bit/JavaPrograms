/*Assignment 5: Find Duplicate Elements
Description:
Create a list containing duplicate integers. Identify all distinct numbers that occur more than once.
Requirements:
•	Use Stream API operations.
•	Use filter() and distinct() where appropriate.
•	Identify duplicate values.
Input:
[10, 20, 30, 20, 40, 10, 50, 30, 60]
Expected Output:
[10, 20, 30]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class FindDuplicate{
	public static void main(String[]args){
		List<Integer>list=List.of(10, 20, 30, 20, 40, 10, 50, 30, 60);
		Stream<Integer>s=list.stream();
		
		Predicate<Integer>p=new Predicate<Integer>(){
			public boolean test(Integer val){
				return 
			}
		};
		
	}
}
