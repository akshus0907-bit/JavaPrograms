/*Generic Class to Store and Display Data
Problem Statement:

Create a generic class named Data<T>.
- Declare a variable value of type T.
- Create a parameterized constructor.
- Create a method display() to print the value.
Create three objects for Integer, String and Double.

Expected Output:
Integer Value: 100
String Value: Java
Double Value: 95.75*/

class Data<T>{
	
	private T value;
	public Data(T value) {
        this.value = value;
    }
	
	public void display(){
		System.out.println(value);
	}
	
	
}
public class DataApp{
	public static void main(String[]args){
		Data<Integer> d=new Data<>(10);
		d.display();
		Data<String>s=new Data<>("java");
		s.display();
	}
}