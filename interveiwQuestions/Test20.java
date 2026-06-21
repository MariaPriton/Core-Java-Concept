package interveiwQuestions;


class Parent5 {
    void show(Object o) { System.out.println("Parent Object"); }
    void show(String s) { System.out.println("Parent String"); }
}

class Child5 extends Parent5 {
    void show(Object o) { System.out.println("Child Object"); }

}

public class Test20 {
    public static void main(String[] args) {
        Parent5 p = new Child5();
        p.show("Hello");
        p.show(p);

        Parent5 p1 = new Parent5();
        p1.show("Hello");
        p1.show(p);
    }
}
