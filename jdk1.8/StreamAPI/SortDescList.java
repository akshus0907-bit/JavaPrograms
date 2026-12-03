/*Assignment 7: Sort Numbers in Descending Order
Description:
Create a list of integers and sort the elements in descending order.
Requirements:
•	Use sorted().
•	Use Comparator.reverseOrder().
•	Collect the result into a new list.
Input:
[15, 45, 10, 60, 30, 20]
Expected Output:
[60, 45, 30, 20, 15, 10]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SortDescList{
	public static void main(String[]args){
		List<Integer>list=List.of(15, 45, 10, 60, 30, 20);
		
		Stream<Integer>s=list.stream();
		Stream<Integer>s2=s.sorted(Comparator.reverseOrder());
		Consumer<Integer>c=(Integer val)->System.out.println(val);
		s2.forEach(c);
	}
}
