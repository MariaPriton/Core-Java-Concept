package JavaCollections;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {

        Queue<String> taskQueue1 = new PriorityQueue<>();
        Queue<String> taskQueue2 = new LinkedList<>();


        // Using LinkedList as a Queue (FIFO)
        Queue<String> taskQueue = new LinkedList<>();

        // Adding tasks (enqueue)
        taskQueue.add("Send Email");
        taskQueue.add("Generate Report");
        taskQueue.add("Backup Database");

        // Processing tasks in FIFO order
        System.out.println("Processing: " + taskQueue.poll()); // Send Email
        System.out.println("Processing: " + taskQueue.poll()); // Generate Report
        System.out.println("Processing: " + taskQueue.poll()); // Backup Database

        // Queue is empty now
        System.out.println("Remaining tasks: " + taskQueue);

        /*👉 Use case: Background job processing (e.g., emails, reports, backups). 👉 Advantage: Simple FIFO order, predictable processing.*/



        PriorityQueue<Integer> emergencyQueue = new PriorityQueue<>();

        // Adding tasks with priority levels (lower number = higher priority)
        emergencyQueue.add(3); // Normal checkup
        emergencyQueue.add(1); // Critical patient
        emergencyQueue.add(2); // Urgent but stable

        // Processing tasks based on priority
        System.out.println("Processing priority: " + emergencyQueue.poll()); // 1 (Critical patient)
        System.out.println("Processing priority: " + emergencyQueue.poll()); // 2 (Urgent)
        System.out.println("Processing priority: " + emergencyQueue.poll()); // 3 (Normal checkup)

        /*👉 Use case: Emergency handling, scheduling jobs with priorities. 👉 Advantage: Automatically processes tasks based on priority instead of arrival order.*/
    }
}
