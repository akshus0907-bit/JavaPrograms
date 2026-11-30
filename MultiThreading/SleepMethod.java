/*Write a Java program to create two threads. Thread 1 should print numbers 
from 1 to 5 with a delay of 2 seconds using sleep(), 
while Thread 2 should print numbers from 10 to 15 without any delay.*/

class MyThread extends  Thread{
	public void run(){
		try{
			for(int i=0;i<5;i++){
				System.out.println(i);
				Thread.sleep(2000);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
class MyThread2 extends Thread{
	public void run(){
		try{
			for(int i=10;i<16;i++){
				System.out.println(i);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
public class SleepMethod{
	public static void main(String[]args){
		MyThread t=new MyThread();
		MyThread2 t2=new MyThread2();
		t.start();
		t2.start();
	}
}