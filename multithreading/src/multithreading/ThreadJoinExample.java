package multithreading;

class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }
    
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println(getName() + " is running: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ThreadJoinExample {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");

        t1.start();  // Start first thread
        try {
            t1.join();  // Wait for t1 to finish before starting t2
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        t2.start();  // Start second thread after t1 completes
    }
}
