/*Write a Java program to create two threads. Set the priority 
of Thread 1 to maximum priority (10) and Thread 2 to minimum 
priority (1). Display the priority of both threads using getPriority().*/

class MyThread extends Thread{
	public void run(){
		System.out.println("thread one ");
	}
}
class MyThread2 extends Thread{
	public void run(){
		System.out.println("thread two");
	}
}
public class GetAndSetpriority{
	public static void main(String[]args){
		MyThread t=new MyThread();
		MyThread2 t2=new MyThread2();
		
		t.setPriority(10);
		t2.setPriority(1);
		
		System.out.println(t.getPriority());
		System.out.println(t2.getPriority());
	}
}