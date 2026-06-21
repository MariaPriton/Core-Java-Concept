package JavaCollections;

import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        
        // Push
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: " + stack);
        
        // Peek
        System.out.println("Top element: " + stack.peek());
        
        // Pop
        System.out.println("Popped: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
        
        // Search
        System.out.println("Position of 10: " + stack.search(10));
        
        // Empty
        System.out.println("Is empty? " + stack.empty());
    }


    /*🔑 Core Stack Operations
1. Push
Adds an element to the top of the stack.

java
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack after pushes: " + stack);
    }
}
Explanation:
push() inserts elements at the top. After pushing 10, 20, 30 → stack looks like [10, 20, 30].

2. Pop
Removes and returns the top element.

java
int popped = stack.pop();
System.out.println("Popped element: " + popped);
System.out.println("Stack after pop: " + stack);
Explanation:
pop() removes the last pushed element (30). Stack becomes [10, 20].

3. Peek
Returns the top element without removing it.

java
int top = stack.peek();
System.out.println("Top element: " + top);
Explanation:
peek() shows the current top (20) but doesn’t remove it.

4. Empty
Checks if the stack is empty.

java
boolean isEmpty = stack.empty();
System.out.println("Is stack empty? " + isEmpty);
Explanation:
Returns true if no elements are present, otherwise false.

5. Search
Finds the position of an element (1-based from the top).

java
int position = stack.search(10);
System.out.println("Position of 10: " + position);
Explanation:
If stack is [10, 20], searching for 10 returns 2 (because 20 is at position 1, 10 at position 2).

📋 Full Example Program
java
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Push
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: " + stack);

        // Peek
        System.out.println("Top element: " + stack.peek());

        // Pop
        System.out.println("Popped: " + stack.pop());
        System.out.println("Stack after pop: " + stack);

        // Search
        System.out.println("Position of 10: " + stack.search(10));

        // Empty
        System.out.println("Is empty? " + stack.empty());
    }
}
📝 Key Notes
Stack in Java is a class in java.util built on top of Vector.

For modern code, many developers prefer Deque (ArrayDeque) for stack operations because it’s faster and more flexible.

Stack operations are O(1) (constant time).*/
}
