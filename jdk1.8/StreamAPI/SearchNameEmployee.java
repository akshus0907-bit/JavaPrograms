/*Assignment 3: Search for a Specific Element
Description:
Create a list of employee names and check whether a particular employee name exists in the list.
Requirements:
•	Use anyMatch().
•	Search for the employee named "Rahul".
•	Return a boolean result.
Input:
["Amit", "Rahul", "Sneha", "Priya", "Vikas"]
Expected Output:
Employee Rahul Found: true*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SearchNameEmployee{
	public static void main(String[]args){
		
		
		Stream<String>s=List.of("Amit","Rahul","Sneha","Priya","Vikas").stream();
		
		

		if(s.anyMatch((String name)-> name.equals("Amit"))){
			System.out.println("employee found");
		}
		else{
			System.out.println("employee not found");
		}
	}
}