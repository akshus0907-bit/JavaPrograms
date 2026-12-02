//WAP to pass number as parameter to Function interface and get its cube 

import java.util.function.*;
public class Cube{
	public static void main(String[]ars){
		
			
		
		System.out.println(((Function<Integer,Integer>)(Integer val)-> val*val*val).apply(5));
	}
}