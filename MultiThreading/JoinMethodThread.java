//join method

class MyThread extends Thread{
	public void run(){
		for(int i=1;i<=5;i++){
			System.out.println(i);
		}
		try{
			Thread.sleep(2000);
		}
		catch(Exception ex){
			System.out.println(ex);
		}
	}
}
public class JoinMethodThread{
	public static void main(String[]args){
		MyThread t=new MyThread();
		t.start();
		
		try{
			t.join();
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}