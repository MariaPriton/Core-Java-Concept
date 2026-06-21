package Thread;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class OrderProcessor {

    // Task 1: Process payment
    private void processPayment() {
        System.out.println("Payment processing started... " + LocalDateTime.now());
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("Payment processed successfully! " + LocalDateTime.now());
    }

    // Task 2: Update inventory
    private void updateInventory() {
        System.out.println("Inventory update started... " + LocalDateTime.now());
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("Inventory updated successfully! " + LocalDateTime.now());
    }

    // Task 3: Send confirmation email
    private void sendConfirmationEmail() {
        System.out.println("Email sending started... " + LocalDateTime.now());
        try { Thread.sleep(4000); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("Confirmation email sent! " + LocalDateTime.now());
    }

    // Run all tasks simultaneously
    public void processOrder() {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(this::processPayment);
        executor.submit(this::updateInventory);
        executor.submit(this::sendConfirmationEmail);
        executor.submit(this::sendConfirmationEmail);//Only we allocated three Threads

        executor.shutdown(); // No new tasks accepted


        /*
        * Behavior:
A fixed thread pool of size 3 means at most 3 tasks run concurrently.

When you submit the 4th task, it doesn’t get rejected — instead, it is placed in an internal queue.

As soon as one of the first 3 tasks finishes, the thread becomes free, and the 4th task starts running.

So you’ll see 3 tasks running in parallel, and the 4th one waiting until a thread is available.
        *
        * */
    }
}

public class ECommerceDemo {
    public static void main(String[] args) {
        System.out.println("Order received... " + LocalDateTime.now());
        OrderProcessor processor = new OrderProcessor();
        processor.processOrder();
    }
}
