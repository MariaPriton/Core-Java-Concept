package Thread;

import java.time.LocalDateTime;

class MyThreadNew extends Thread {
    public void run() {
        Thread t1 = new Thread(this::processData);
        Thread t2 = new Thread(() -> {
            try {
                calculateSum(5, 10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        Thread t3 = new Thread(() -> {
            try {
                displayMessage("Thread execution complete!" + LocalDateTime.now());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Start all threads simultaneously
        t1.start();
        t2.start();
        t3.start();
    }

    private void processData() {
        System.out.println("Processing data..." + LocalDateTime.now());
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("Data processed." + LocalDateTime.now());
    }

    private void calculateSum(int a, int b) throws InterruptedException {
        System.out.println("Sum Process Start ..." + LocalDateTime.now());
        int sum = a + b;
        System.out.println("Sum = " + sum);
        Thread.sleep(3000);
        System.out.println("Sum Process End ..." + LocalDateTime.now());
    }

    private void displayMessage(String msg) throws InterruptedException {
        System.out.println("Display Process Start..." + LocalDateTime.now());
        System.out.println(msg);
        Thread.sleep(5000);
        System.out.println("Display Process End..." + LocalDateTime.now());
    }
}

public class ThreadDemoAllSimultanously {
    public static void main(String[] args) {
        System.out.println("Thread Allocation Start ....");
        MyThreadNew t = new MyThreadNew();
        t.start();
        System.out.println("Thread Allocation End ....");

    }
}
