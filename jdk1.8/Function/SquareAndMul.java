/*We want to pass input value to function number
 and first calculate its square and square multiply by 2 */
 
 import java.util.function.*;
 public class SquareAndMul{
	 public static void main(String[]args){
	  
	   
	   
	   
	   
	  
	   System
	   .out
	   .println(((Function<Integer,Integer>)
	   ((Function<Integer,Integer>)
	   (Integer value)-> value*2)
	   .compose((( Function<Integer,Integer>)
	   (Integer val)->val*val)))
	   .apply(5));
	 }
 }