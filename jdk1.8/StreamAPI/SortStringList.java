/*Assignment 8: Sort Employee Names Alphabetically
Description:
Create a list of employee names and sort them alphabetically.
Requirements:
•	Use sorted().
•	Sort names in alphabetical order.
•	Collect the result into a new list.
Input:
["Vikas", "Amit", "Sneha", "Rahul", "Priya"]
Expected Output:
["Amit", "Priya", "Rahul", "Sneha", "Vikas"]*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class SortStringList{
	public static void main(String[]args){
		List<String>list=List.of("Vikas", "Amit", "Sneha", "Rahul", "Priya");
		Stream<String>s=list.stream();
		
		Stream<String>s2=s.sorted();
		Consumer<String>c=new Consumer<String>(){
			public void accept(String s){
				System.out.println(s);
			}
		};
		s2.forEach(c);
		}
}
