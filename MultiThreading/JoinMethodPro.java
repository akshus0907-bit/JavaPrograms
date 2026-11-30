/*Question: Write a Java program to create two threads. 
Thread 1 should print numbers from 1 to 5, and
 Thread 2 should print numbers from 10 to 15. Use the join()
 method to make Thread 2 wait until Thread 1 completes its execution.*/
 
 class MyThread extends Thread{
	 public void run(){
		 for(int i=0;i<5;i++){
			 System.out.println(i);
		 }
	 }
 }
 class MyThread2 extends Thread{
	 public void run(){
		for(int i=10;i<15;i++){
			System.out.println(i);
		}
	 }
 }
 public class JoinMethodPro{
	 public static void main(String[]args) throws Exception{
	  MyThread t=new MyThread();
	  MyThread2 t2=new MyThread2();
	  t.start();
	  t.join(2000);
	  t2.start();
	 }
 }