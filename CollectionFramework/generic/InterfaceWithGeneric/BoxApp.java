/*Q2. Generic Class with Setter and Getter
Problem Statement:

Create a generic class named Box<T>.

Create two methods:
- setValue(T value) – store the value.
- getValue() – return the stored value.
Create objects for String and Integer.

Expected Output:
Stored Value: Akshata
Stored Value: 500*/

class Box<T>{
	private T value;
	public void setvalue(T value){
		this.value=value;
	}
	public T getValue(){
		return  value;
	}
}
public class BoxApp{
	public static void main(String[]args){
		Box<String>b=new Box<>();
		b.setvalue("Akshata");
		System.out.println(b.getValue());
	}
}