/*Q3. Generic Interface for Student Information
Problem Statement:

Create a generic interface named Information<T> containing a method showDetails(T data).

Implement this interface in two different classes:
1. StudentInformation – displays student name.
2. RollNumberInformation – displays student roll number.
Expected Output:
Student Name: Akshata
Roll Number: 101


Constraint:
- Use a generic interface.
- Use String for student name.
- Use Integer for roll number.*/

interface Student<T>{
	public void studentInfo(T value);
		
}
class StudentInformation implements Student<String>{
	public void studentInfo(String value){
		System.out.println("student name="+value);
	}
} 
class RollNumberInformation implements Student<Integer>{
	public void studentInfo(Integer value){
		System.out.println("student RollNumber= "+value);
	}
}
public class StudentInfoApp{
	public static void main(String[]args){
		StudentInformation s=new StudentInformation();
		s.studentInfo("Akshata");
		
		RollNumberInformation r=new RollNumberInformation();
		r.studentInfo(2);
	}
}