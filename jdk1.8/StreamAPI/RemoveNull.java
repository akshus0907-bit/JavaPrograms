/*Assignment 13: Remove Null Values from a List
Description:
Create a list of employee names containing some null values. Remove all null elements using the Stream API.
Requirements:
•	Use filter().
•	Remove null values.
•	Collect valid employee names.
Input:
["Amit", null, "Rahul", "Sneha", null, "Priya"]
Expected Output:
["Amit", "Rahul", "Sneha", "Priya"]*/


import java.util.function.*;
import java.util.*;
import java.util.stream.*;
public class RemoveNull{
	public static void main(String[]args){
		
	
			
		((Stream<String>)((Stream<String>)((List<String>)Arrays.asList("Amit", null, "Rahul", "Sneha", null, "Priya")).stream())
		.filter(((Predicate<String>)(String val)-> val!=null))).forEach(((Consumer<String>)(String value)->System.out.println(value)));
		
	}
}
