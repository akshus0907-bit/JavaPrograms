/*Assignment 14: Remove Names Starting with a Specific Character
Description:
Create a list of employee names and remove all names starting with the character 'A'.
Requirements:
•	Use filter().
•	Use startsWith().
•	Generate a new list excluding names starting with A.
Input:
["Amit", "Rahul", "Ankit", "Sneha", "Ajay", "Priya"]
Expected Output:
["Rahul", "Sneha", "Priya"]
*/

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class StartWithA{
	public static void main(String[]args){
		List<String>list=List.of("Amit", "Rahul", "Ankit", "Sneha", "Ajay", "Priya");
		Stream<String>s1=list.stream();
		
		Predicate<String>p=new Predicate<String>(){
			public boolean test(String val){
				return val.startsWith("A");
			}
		};
		Stream<String>s2=s1.filter(p);
		Consumer<String>c=new Consumer<String>(){
			public void accept(String value){
				System.out.println(value);
			}
		};
		s2.forEach(c);
	}
}