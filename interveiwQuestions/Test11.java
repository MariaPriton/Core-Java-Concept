package interveiwQuestions;

public class Test11 {
}

class Parent1 {
    static { System.out.print("P "); }
    { System.out.print("Q "); }
    Parent1() { System.out.print("R "); }

    public void sayHello(){
        System.out.println("Hello From Parent");
    }
    void secret() { System.out.println("Parent secret"); }
}
class Child1 extends Parent1 {
    static { System.out.print("X "); }
    { System.out.print("Y "); }
    Child1() { System.out.print("Z "); }
    public static void main(String[] args) {
        Parent1 parent1 = new Child1();
        parent1.sayHello();
        parent1.secret();
        System.out.println("**********************************************************");

        Parent1 parent2 = new Parent1();
        parent2.sayHello();
        System.out.println("**********************************************************");

        Child1 child1 = new Child1();
        child1.sayHello();
        System.out.println("**********************************************************");
    }

    @Override
    public void sayHello(){
        System.out.println("Hello From Child");
    }
}

