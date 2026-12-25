//stop method
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.out.println(ex);
            }
        }
    }
}

public class StopMethod {
    public static void main(String[] args) {

        MyThread t = new MyThread();

        t.start();

        try {
            t.join(3000);
			System.out.println("main thread completed");
        } catch (InterruptedException ex) {
            System.out.println(ex);
        }

        t.join();

        System.out.println("Thread stopped");
    }
}