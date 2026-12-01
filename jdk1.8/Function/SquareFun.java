//take and number calcualte square and then multiple by 2
import java.util.function.*;
public class SquareFun{
	public static void main(String[]arge){
		
			
		
		int result=
		((Function<Integer,Integer>)((Function <Integer,Integer>)(Integer value)->value*2).compose(((Function<Integer,Integer>)(Integer val)->val*val))).apply(5);
		System.out.println(result);
	}
}
