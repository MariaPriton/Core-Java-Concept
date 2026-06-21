package Volatile;

class Worker extends Thread {
//    private volatile boolean running = true; // shared flag
    private  boolean running = true; // shared flag









    @Override
    public void run() {
        while (running) {
            System.out.println("Worker is running...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Worker stopped.");
    }

    public void stopWorker() {
        running = false; // change visible to all threads immediately
    }
}

public class VolatileDemo {
    public static void main(String[] args) throws InterruptedException {
        Worker worker = new Worker();
        worker.start();

        Thread.sleep(2000); // let worker run for a while
        System.out.println("Requesting worker to stop...");
        worker.stopWorker();
    }
}

