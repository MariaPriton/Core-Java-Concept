package Thread;

import java.time.LocalDateTime;

class MyThread extends Thread {

    // This is the entry point for the thread
//    Here all the method are start from one after completion another
    public void run() {
        System.out.println("Thread started..."+ LocalDateTime.now());
        processData();
        try {
            calculateSum(5, 10);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            displayMessage("Thread execution complete!"+LocalDateTime.now());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // Helper method 1
    private void processData() {
        System.out.println("Processing data..."+LocalDateTime.now());
        // Simulate work
        try {
            Thread.sleep(1000); // pause for 1 second
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Data processed."+LocalDateTime.now());
    }

    // Helper method 2
    private void calculateSum(int a, int b) throws InterruptedException {
        System.out.println("Sum Process Start ..."+LocalDateTime.now());
        int sum = a + b;
        System.out.println("Sum = " + sum);
        Thread.sleep(3000);
        System.out.println("Sum Process End ..."+LocalDateTime.now());
    }

    // Helper method 3
    private void displayMessage(String msg) throws InterruptedException {
        System.out.println("Display Process Start..."+LocalDateTime.now());
        System.out.println(msg);
        Thread.sleep(5000);
        System.out.println("Display Process End..."+LocalDateTime.now());
    }
}

public class ThreadDemoOneAfterAnother {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();  // This will trigger run(), which internally calls other methods
    }
}


//Note :
/*MyThread class can contain multiple methods, not just run(). The key point is that only the run() method defines what the thread executes when you call start(), but you can add other helper methods inside the class to support the thread’s work.*/


/*
* 🔹 How It Works
You define multiple methods inside your thread class (processData, calculateSum, displayMessage).

The run() method acts as the controller — it decides which methods to call and in what order.

When you call start(), the JVM creates a new thread and executes the run() method, which in turn calls your helper methods.
* */