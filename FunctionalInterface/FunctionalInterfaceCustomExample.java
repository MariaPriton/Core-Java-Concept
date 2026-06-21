package FunctionalInterface;

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b); // Single abstract method
}

@FunctionalInterface interface StringProcessor { String process(String input); }

@FunctionalInterface interface MessagePrinter { void printMessage(); }

public class FunctionalInterfaceCustomExample {
    public static void main(String[] args) {
        // Using lambda expressions
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;

        System.out.println("Addition: " + addition.operate(5, 3));       // 8
        System.out.println("Multiplication: " + multiplication.operate(5, 3)); // 15


        // Lambda to convert string to uppercase
        StringProcessor toUpper = s -> s.toUpperCase(); // Lambda to reverse a string
        StringProcessor reverse = s -> new StringBuilder(s).reverse().toString();
        System.out.println(toUpper.process("hello")); // HELLO '
        System.out.println(reverse.process("world")); // dlrow



        MessagePrinter helloPrinter = () -> System.out.println("Hello, Functional Interface!");
        helloPrinter.printMessage();
    }
}


