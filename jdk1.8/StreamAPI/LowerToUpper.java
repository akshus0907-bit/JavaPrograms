/*Assignment 16: Convert All Names into Uppercase
Description:
Create a list of employee names and convert all names into uppercase using the Stream API.
Requirements:
•	Use map().
•	Use toUpperCase().
•	Collect the converted names into a new list.
Input:
["amit", "rahul", "sneha", "priya"]
Expected Output:
["AMIT", "RAHUL", "SNEHA", "PRIYA"]*/

import java.util.function.*;
import java.util.*;
import java.util.stream.*;
public class LowerToUpper{
	public static void main(String[]args){
		List<String>list=List.of("amit", "rahul", "sneha", "priya");
		Stream<String>s1=list.stream();
		
		Function<String,String>f=new Function<String,String>(){
			public String apply(String val){
				return val.toUpperCase();
			}
		};
		Stream<String>s2=s1.map(f);
		Consumer<String>c=new Consumer<String>(){
			public void accept(String value){
				System.out.println(value);
			}
		};
		s2.forEach(c);
	}
}
