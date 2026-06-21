package FunctionalInterface;

import java.util.function.*;

public class FunctionalInterfaceInBuildExample {

    public static void main(String[] args) {
        /*
        * Purpose: Tests a condition and returns true or false.

Method: boolean test(T t)*/
        Predicate<String> isLongWord = s -> s.length() > 5;

        System.out.println(isLongWord.test("Hello"));     // false
        System.out.println(isLongWord.test("Computer"));  // true

        /*Explanation:

isLongWord checks if a string’s length is greater than 5.

Useful for filtering collections.*/




        /*
        *
        * 2. Function
Purpose: Takes one input and returns one output.

Method: R apply(T t)*/
        Function<String, Integer> lengthFinder = s -> s.length();
        System.out.println(lengthFinder.apply("Hello")); // 5
        System.out.println(lengthFinder.apply("Computer")); // 8

        /*
        *
        * Explanation:

Converts a String into its length (Integer).

Often used in mapping operations.*/


        /*
        *
        * 3. Consumer
Purpose: Takes input, performs an action, returns nothing.

Method: void accept(T t)*/

        Consumer<String> printer = s -> System.out.println("Value: " + s);
        printer.accept("Hello"); printer.accept("World");
        /*
        * Explanation:

Prints the given string.

Commonly used in forEach().*/


        /*
        *
        * 4. Supplier
Purpose: Provides a value without input.

Method: T get()*/
        Supplier<Double> randomNumber = () -> Math.random();
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());

        /*
        * Explanation:

Generates random numbers.

Useful for deferred or repeated value generation.*/

        /*
        * 5. BiFunction
Purpose: Takes two inputs, returns one output.

Method: R apply(T t, U u)*/

        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        System.out.println(sum.apply(5, 3)); // 8

        /*
        * Explanation:

Adds two integers.

Useful for combining values.*/


        /*
        * 6. UnaryOperator & BinaryOperator
UnaryOperator: Special case of Function<T, T> (same input and output type).

BinaryOperator: Special case of BiFunction<T, T, T> (same input types and output type).*/

        UnaryOperator<Integer> square = x -> x * x;
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println(square.apply(4)); // 16
        System.out.println(multiply.apply(3, 5)); // 15







        IntPredicate isEven = x -> x % 2 == 0;
        LongPredicate isPositive = l -> l > 0;
        DoublePredicate isGreaterThanTen = d -> d > 10.0;
        System.out.println(isEven.test(4)); // true
        System.out.println(isPositive.test(-5L)); // false
        System.out.println(isGreaterThanTen.test(12.5)); // true



        IntFunction<String> intToString = i -> "Number: " + i;
        LongFunction<String> longToString = l -> "Long value: " + l;
        DoubleFunction<String> doubleToString = d -> "Double value: " + d;
        System.out.println(intToString.apply(10));
        System.out.println(longToString.apply(100000L));
        System.out.println(doubleToString.apply(3.14));



        IntSupplier randomInt = () -> (int)(Math.random() * 100);
        LongSupplier currentTime = () -> System.currentTimeMillis();
        DoubleSupplier randomDouble = () -> Math.random();
        System.out.println("Random int: " + randomInt.getAsInt());
        System.out.println("Current time: " + currentTime.getAsLong());
        System.out.println("Random double: " + randomDouble.getAsDouble());


        IntUnaryOperator square1 = i -> i * i;
        LongUnaryOperator triple = l -> l * 3;
        DoubleUnaryOperator half = d -> d / 2;
        System.out.println(square1.applyAsInt(4)); // 16
        System.out.println(triple.applyAsLong(10L)); // 30
        System.out.println(half.applyAsDouble(8.0)); // 4.0



        IntBinaryOperator add = (a, b) -> a + b;
        LongBinaryOperator multiply1 = (a, b) -> a * b;
        DoubleBinaryOperator average = (a, b) -> (a + b) / 2;
        System.out.println(add.applyAsInt(5, 3)); // 8
        System.out.println(multiply1.applyAsLong(4L, 6L)); // 24
        System.out.println(average.applyAsDouble(2.0, 8.0)); // 5.0



        BiPredicate<String, Integer> longerThan = (str, len) -> str.length() > len;
        System.out.println(longerThan.test("Hello", 3)); // true
        System.out.println(longerThan.test("Hi", 3)); // false


        BiConsumer<String, Integer> printer1 = (name, age) -> System.out.println(name + " is " + age + " years old");
        printer1.accept("Alice", 25);
        printer1.accept("Bob", 30);

    }
}


/*
*
*
* Summary Table
Functional Interface	  Method Signature	          Purpose
Predicate	              boolean test(T t)	          Condition check (true/false)
Function	              R apply(T t)	              Transform input → output
Consumer	              void accept(T t)	          Perform action, no return
Supplier	              T get()	                  Provide value, no input
BiFunction	              R apply(T t, U u)	          Combine two inputs → output
UnaryOperator	          T apply(T t)	              One input → same type output
BinaryOperator	          T apply(T t1, T t2)	      Two inputs → same type output
*/

