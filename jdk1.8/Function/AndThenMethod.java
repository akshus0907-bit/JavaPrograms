 /*WAP to pass parameter to function interface first multiply parameter 
 by 2 and after that calculate square of multiplied value*/
 
 import java.util.function.*;
 
 public class AndThenMethod{
	public static void main(String[]args){
		
			
			
		System.out.println(((Function<Integer ,Integer>)((Function<Integer,Integer>)(Integer value)-> value*2).andThen(((Function<Integer,Integer>)(Integer val)->val*val))).apply(5)
		);
	}
 }