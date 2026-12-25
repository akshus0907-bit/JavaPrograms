//sleep method of thread class
class MyThread extends Thread{
	public void run(){
		for(int i=1;i<=5;i++){
			System.out.println("thread 1="+i);
		}
		try{
		Thread.sleep(5000);
	}
	catch(Exception ex){
		System.out.println(ex);
	}
}
}

class MyThread2 extends Thread{
	public void run(){
		for(int i=1;i<=5;i++){
			System.out.println("thread 2="+i);
		}
		try{
			t.join(3000);
			System.out.println("main thread completed");
		}
		catch(Exception ex){
			System.out.println(ex);
		}
	}
}
public class SleepMethodThread{
	public static void main(String[]args){
		MyThread t=new MyThread();
		MyThread2 t2=new MyThread2();
		t.start();
		t2.start();
		System.out.println(t.isAlive());
		
	} 
}