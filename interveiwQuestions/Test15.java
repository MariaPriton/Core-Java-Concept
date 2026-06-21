package interveiwQuestions;


class Parent3 {
    void show(String s) { System.out.println("Parent: " + s); }
}

class Child3 extends Parent3 {
    void show(Object o) { System.out.println("Child: " + o); }

    public static void main(String[] args) {
        Parent3 p = new Child3();
        p.show("1");

        Child3 e = new Child3();
        e.show(1);


    }
}
