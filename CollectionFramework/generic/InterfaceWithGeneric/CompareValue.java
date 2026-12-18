/*Q4. Generic Interface for Comparing Two Values
Problem Statement:
Create a generic interface named Compare<T> containing a method compare(T a, T b).
Implement this interface in a class named IntegerCompare.
The class should compare two integer values and display which value is greater.

Input:
First Value: 50
Second Value: 30

Expected Output:
50 is greater
Constraint:
- Use a generic interface.
- Do not create separate interfaces for different data types.*/

interface CompareVal<T>{
	public void Compare(T a,T b);
}
class IntegerCompare implements  CompareVal<Integer>{
	public void Compare(Integer a,Integer b){
		if(a>b){
			System.out.println("greater number="+a);
		}
		else{
			System.out.println("greater number"+b);
		}
	
	}
}
public class CompareValue{
	public static void main(String[]args){
		IntegerCompare c=new IntegerCompare();
		c.Compare(10,20);
	}
}