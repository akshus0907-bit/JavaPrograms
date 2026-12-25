//setname and getname
class MyThread extends Thread{
	public void run(){

		System.out.println(Thread.currentThread().getName());
	}
	
		
	}
	public class SetNameAndGetName{
		public static void main(String[]args){
			MyThread t=new MyThread();
				t.start();
				t.setName("thread1");
			
		}
		
	}
