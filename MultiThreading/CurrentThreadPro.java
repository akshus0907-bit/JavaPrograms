/*Write a Java program to create two threads and display 
the currently executing thread name using the 
currentThread() method. Also display the main thread name.*/

class MyThread extends Thread{
	public void run(){
		System.out.println("current thread="+Thread.currentThread().getName());
	}
}

class MyThread2 extends Thread{
	public void run(){
		System.out.println("current Thread="+Thread.currentThread().getName());
	}
}
public class CurrentThreadPro{
	public static void main(String[]args){
		MyThread t=new MyThread();
		MyThread2 t2=new MyThread2();
		
		 System.out.println("main Thread execution="+Thread.currentThread().getName());
		t.setName("first thread");
		t2.setName("second Thread");
		t.start();
		t2.start();
	}
}