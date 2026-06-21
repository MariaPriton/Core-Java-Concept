package Interface;

interface Shape {
    double area();
}

class Circle implements Shape {
    double radius;
    Circle(double r) { radius = r; }
    public double area() { return Math.PI * radius * radius; }
}

class Rectangle implements Shape {
    double length, width;
    Rectangle(double l, double w) { length = l; width = w; }
    public double area() { return length * width; }
}


interface Logger { void log(String message); // Default method
 default void info(String message) {
     log("INFO: " + message);
 } // Static method
     static void error(String message) {
     System.out.println("ERROR: " + message); }
}
class ConsoleLogger implements Logger { public void log(String message) { System.out.println(message); } }

public class InterfaceExample {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());


        Logger logger = new ConsoleLogger();
        logger.info("Application started"); // uses default method
        Logger.error("Something went wrong!"); // uses static method
    }
}


