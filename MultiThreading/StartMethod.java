/*Write a Java program to create two threads. Thread 1 should print numbers from 1 to 5, 
and Thread 2 should print numbers from 10 to 15. 
Execute both threads using the start() method.*/

class MyThread extends Thread{
	public void run(){
		for(int i=0;i<5;i++){
			System.out.println(i);
		}
		
	}
	
}
class MyThread2 extends Thread{
	public void run(){
		for(int i=0;i<5;i++){
			System.out.println(i);
		}
	}
}
public class StartMethod{
	public static void main(String[]args){
		MyThread t=new MyThread();
		MyThread2 t2=new MyThread2();
		
		t.start();
		t2.start();
	}
}