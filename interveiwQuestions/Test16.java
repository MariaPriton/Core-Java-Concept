package interveiwQuestions;


class Parent4 {
    static { System.out.print("P1 "); }
    { System.out.print("P2 "); }
    Parent4() { System.out.print("P3 "); }
}

class Child4 extends Parent4 {
    static { System.out.print("C1 "); }
    { System.out.print("C2 "); }
    Child4() { System.out.print("C3 "); }

    public static void main(String[] args) {
        new Child4();
        new Child4();
    }
}
