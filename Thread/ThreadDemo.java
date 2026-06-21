package Thread;


import java.util.concurrent.*;

//Here Thread is the class
class MyThread1 extends Thread {
    public void run() { stepOne(); stepTwo(); stepThree(); }
    private void stepOne() { System.out.println("Thread: Step 1 running..."); }
    private void stepTwo() { System.out.println("Thread: Step 2 running..."); }
    private void stepThree() { System.out.println("Thread: Step 3 running..."); }
}

//Here Runnable is the Interface
class MyRunnable implements Runnable {
    public void run() { taskA(); taskB(); taskC(); }
    private void taskA() { System.out.println("Runnable: Task A running..."); }
    private void taskB() { System.out.println("Runnable: Task B running..."); }
    private void taskC() { System.out.println("Runnable: Task C running..."); }
}

class MyCallable implements Callable<String> {
    public String call() throws Exception {
        stepOne();
        stepTwo();
        return "Callable finished successfully!";
    }
    private void stepOne() { System.out.println("Callable: Step 1 running..."); }
    private void stepTwo() { System.out.println("Callable: Step 2 running..."); }
}


class MyCallable2 implements Callable<String> {
    public String call() throws Exception {
        Thread t1 = new Thread(() -> stepOne());
        Thread t2 = new Thread(() -> stepTwo()); // Start both threads
        t1.start();
        t2.start(); // Wait for them to finish
        t1.join();
        t2.join();
        return "Callable finished successfully!";
    }
    private void stepOne() { System.out.println("Callable: Step 1 running..."); }
    private void stepTwo() { System.out.println("Callable: Step 2 running..."); }
}

public class ThreadDemo {
    public static void main(String[] args) throws Exception {
        MyThread1 t1 = new MyThread1();
        t1.start(); // Executes run(), which calls stepOne, stepTwo, stepThree

        Thread t2 = new Thread(new MyRunnable());
        t2.start();


        Thread t3 = new Thread(String.valueOf(new MyCallable()));
        t3.start();

        MyCallable myCallable = new MyCallable();
        myCallable.call();


        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> future = executor.submit(new MyCallable());
        String result = future.get(); // waits for result System.out.println("Result: " + result); executor.shutdown();
        System.out.println(result);


        MyCallable callable = new MyCallable();
        String result1 = callable.call(); // directly call it System.out.println("Result: " + result);
        System.out.println(result1);

    }
}
