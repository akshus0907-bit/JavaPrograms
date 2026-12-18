/*Q2. Generic Interface for Mathematical Operations
Problem Statement:

Create a generic interface named Calculator<T> containing two methods:
- add(T a, T b)
- multiply(T a, T b)
Implement this interface in a class named IntegerCalculator.

Perform addition and multiplication of two integer numbers.

Input:
Enter first number: 10
Enter second number: 20


Expected Output:
Addition: 30
Multiplication: 200*/

interface Calculator<T>{
	public void add(T a,T b);
	public void multiply(T a,T b);
	
}
class Addition implements Calculator<Integer>{
	public void add(Integer a,Integer b){
		System.out.println("Addition is ="+(a+b));
	}
	public void multiply(Integer a,Integer b){
		System.out.println("Multiplicatio is ="+(a*b));
	}
	
}

public class CalculatorApp{
	public static void main(String[]args){
		Addition a=new Addition();
		a.add(20,30);
		
		a.multiply(20,30);
	}
}