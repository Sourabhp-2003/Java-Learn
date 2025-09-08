package multithreading;

//Create a thread by extending the Thread class
class MyThread extends Thread {//or by class implementing runnable interface.
	//class MyRunnable implements Runnable {
 public void run() {
     for(int i = 1; i <= 5; i++) {
         System.out.println(Thread.currentThread().getName() + " is running: " + i);
         try {
             Thread.sleep(500);  // Pause for half a second
         } catch (InterruptedException e) {
             e.printStackTrace();
         }
     }
 }
}

public class multithread {
 public static void main(String[] args) {
     MyThread t1 = new MyThread();
     MyThread t2 = new MyThread();

     t1.setName("Thread-1");
     t2.setName("Thread-2");

     t1.start();  // Start first thread
     t2.start();  // Start second thread
 }
}
