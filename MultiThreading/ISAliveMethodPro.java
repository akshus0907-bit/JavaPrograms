//isAlive Method

class MyThread extends Thread{
	public void run(){
		try{
			for(int i=0;i<5;i++){
				System.out.println(i);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
public class ISAliveMethodPro{
	public static void main(String[]args){
		MyThread t=new MyThread();
	
		
		System.out.println(t.isAlive());
		t.start();
		System.out.println(t.isAlive());
		
	}
}