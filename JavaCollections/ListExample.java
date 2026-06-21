package JavaCollections;

import java.util.*;

import java.util.ArrayList;


import java.util.LinkedList;



public class ListExample {
    public static void main(String[] args) throws InterruptedException {

        ArrayList<String> listArr = new ArrayList<>();

        // Adding elements
        listArr.add("Apple");
        listArr.add("Banana");
        listArr.add("Cherry");




        // Access by index (fast O(1))
        System.out.println("Second element: " + listArr.get(1));

        // Iteration (fast due to contiguous memory)
        for (String fruit : listArr) {
            System.out.println(fruit);
        }

        listArr.add(1,"Priton");
        System.out.println(listArr);

        // Removing element (requires shifting, O(n))
        listArr.remove(1);
        System.out.println("After removal: " + listArr);


        LinkedList<String> list = new LinkedList<>();

        // Adding elements
        list.add("Task1");
        list.add("Task2");
        list.add("Task3");

        LinkedList copy = new LinkedList<>();
        list.descendingIterator().forEachRemaining(copy::add);
        System.out.println("Reversed Iterated List : "+copy);

        // Insert in the middle (efficient O(1) if node reference known)
        list.add(1, "UrgentTask");
        System.out.println("After insertion: " + list);

        // Remove from the front (efficient O(1))
        list.removeFirst();
        System.out.println("After removing first: " + list);

        // Use as a stack (LIFO)
        list.push("StackTask");
        System.out.println("After push: " + list);

        // Use as a queue (FIFO)
        String nextTask = list.poll();
        System.out.println("Polled task: " + nextTask);


        /*1. ArrayList
Backed by a dynamic array.

Fast random access (get()), slower insert/delete in middle.

Best for search-heavy operations.*/
        List<String> list1 = new ArrayList<>();
        list1.add("Apple");
        list1.add("Banana");
        list1.add("Mango");
        System.out.println("ArrayList: " + list1);
        System.out.println("First element: " + list1.get(0));



        /*
        * 2. LinkedList
Backed by a doubly-linked list.

Fast insertion/deletion, slower random access.

Best for frequent add/remove operations.
        * */
        List<String> listLink = new LinkedList<>();
        listLink.add("Dog");
        listLink.add("Cat");
        listLink.add("Horse");
        listLink.remove("Cat"); // quick removal
        System.out.println("LinkedList: " + listLink);


        /*
        *
        * 3. Vector
Legacy class, synchronized (thread-safe).

Slower than ArrayList due to synchronization overhead.

Best for multi-threaded environments.*/
        List<Integer> listVector = new Vector<>();
        listVector.add(10);
        listVector.add(20);
        listVector.add(30); System.out.println("Vector: " + listVector);



        // Thread-safe collection
        List<String> vector = new Vector<>();

        // Not thread-safe collection
        List<String> arrayList = new ArrayList<>();

        // Create two threads that add elements simultaneously
        Runnable task1 = () -> {
            for (int i = 0; i < 1000; i++) {
                vector.add("V1-" + i);
                arrayList.add("A1-" + i);
            }
        };

        Runnable task2 = () -> {
            for (int i = 0; i < 1000; i++) {
                vector.add("V2-" + i);
                arrayList.add("A2-" + i);
            }
        };

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // Vector will always have 2000 elements (thread-safe)
        System.out.println("Vector size: " + vector.size());

        // ArrayList may have <2000 elements due to race conditions
        System.out.println("ArrayList size: " + arrayList.size());


        /*🔍 What Happens Here
        Two threads (t1 and t2) run at the same time, each adding 1000 elements.

                Vector ensures synchronization → final size is always 2000.

        ArrayList is not synchronized → sometimes size is less than 2000, because threads overwrite each other’s work.*/






       /* 4. Stack (extends Vector)
        Implements LIFO (Last-In-First-Out).

                Specialized for stack operations (push, pop, peek).*/
        Stack<String> stack = new Stack<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        System.out.println("Stack: " + stack);
        System.out.println("Popped: " + stack.pop());
        System.out.println("Top element: " + stack.peek());



      /*  🔹 Why Stack is a List
        Since Vector implements List, all its subclasses (including Stack) also implement List.

                This means you can treat a Stack as a List and use all List methods (add(), get(), remove(), etc.).

        However, Stack adds specialized methods for LIFO operations:

        push(E item) → adds an element to the top.

        pop() → removes and returns the top element.

        peek() → returns the top element without removing.

        empty() → checks if the stack is empty.*/

        List<String> listStack = new Stack<>();

        // Using List methods
        listStack.add("Apple");
        listStack.add("Banana");
        listStack.add("Mango");

        System.out.println("List view of Stack: " + listStack);

        // Casting back to Stack to use stack-specific methods
        Stack<String> stack1 = (Stack<String>) listStack;
        stack1.push("Orange");
        System.out.println("After push: " + stack1);

        System.out.println("Popped: " + stack1.pop());
        System.out.println("Top element: " + stack1.peek());



    }


      /*  ✅ Summary
        ArrayList → Fast access, slower insert/delete.

                LinkedList → Fast insert/delete, slower access.

                Vector → Thread-safe, legacy.

                Stack → LIFO operations.*/

}






