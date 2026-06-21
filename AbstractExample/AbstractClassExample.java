package AbstractExample;

abstract class Animal {

    // Abstract method (must be implemented by subclasses)
    abstract void sound();

    // Concrete method (common functionality)
    void sleep() {
        System.out.println("Sleeping...");
    }
}

class Dog extends Animal {
    Integer count;
    Dog(Integer count){
        this.count=count;
    }

    @Override
    void sound() {
        System.out.println("Woof Woof!");
    }
}

class Cat extends Animal {
    Integer count;
    Cat(Integer count){
        this.count=count;
    }
    @Override
    void sound() {
        System.out.println("Meow Meow!");
    }
}

public class AbstractClassExample {
    public static void main(String[] args) {
        Animal dog = new Dog(10);
        Animal cat = new Cat(10);

        dog.sound(); // Woof Woof!
        dog.sleep(); // Sleeping...

        cat.sound(); // Meow Meow!
        cat.sleep(); // Sleeping...
    }
}

