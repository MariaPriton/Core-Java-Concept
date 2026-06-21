package Thread;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

class SharedResource {
    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value) {
        while (hasData) { // wait until data is consumed
            try { wait(); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        data = value;
        hasData = true;
        System.out.println("Produced: " + value);
        notify(); // signal consumer
    }

    public synchronized void consume() {
        while (!hasData) { // wait until data is produced
            try { wait(); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        System.out.println("Consumed: " + data);
        hasData = false;
        notify(); // signal producer
    }
}

public class WaitNotifyDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) resource.produce(i);
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) resource.consume();
        });

        producer.start();
        consumer.start();









        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        Runnable producer1 = () -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    queue.put(i); // waits if full
                    System.out.println("Produced: " + i);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }};
            Runnable consumer1 = () -> {
                try {
                    for (int i = 1; i <= 5; i++) {
                        int value = queue.take(); // waits if empty
                        System.out.println("Consumed: " + value);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            };
            new Thread(producer1).start();
            new Thread(consumer1).start();

    }
}
