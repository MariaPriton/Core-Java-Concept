package JavaCollections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeueExample {
    public static void main(String[] args) {

        Deque<String> actions1 = new ArrayDeque<>();
        Deque<String> actions2 = new LinkedList<>();
        // Using ArrayDeque as a stack (LIFO)
        Deque<String> actions = new ArrayDeque<>();

        // User performs actions
        actions.push("Open Document");
        actions.push("Edit Text");
        actions.push("Save File");

        // Undo last actions
        System.out.println("Undo: " + actions.pop()); // Save File
        System.out.println("Undo: " + actions.pop()); // Edit Text

        // Remaining actions
        System.out.println("Remaining actions: " + actions);


        // Using LinkedList as a deque
        Deque<String> tasks = new LinkedList<>();

        // Adding tasks at both ends
        tasks.addLast("Send Email");      // Normal task
        tasks.addLast("Generate Report"); // Normal task
        tasks.addFirst("Critical Alert"); // High-priority task at front

        // Processing tasks
        System.out.println("Processing: " + tasks.pollFirst()); // Critical Alert
        System.out.println("Processing: " + tasks.pollFirst()); // Send Email
        System.out.println("Processing: " + tasks.pollFirst()); // Generate Report

    }
}

