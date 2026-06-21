package classStructure;

 class OuterClass {

    // Static nested class
    public static class StaticNested {
        public void printMessage() {
            System.out.println("Hello from static nested class!");
        }
    }

    // Non-static inner class
    public class Inner {
        public void printMessage() {
            System.out.println("Hello from inner class!");
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        // Static nested class can be created directly
        OuterClass.StaticNested nested = new OuterClass.StaticNested();
        nested.printMessage();

        // Inner class requires an instance of OuterClass
        OuterClass outer = new OuterClass();
        OuterClass.Inner inner = outer.new Inner();
        inner.printMessage();
    }
}


