package interveiwQuestions;


class Outer {
    class Inner { void show() { System.out.println("Inner"); } }
    static class Nested { void show() { System.out.println("Nested"); } }

    public static void main(String[] args) {
        Outer outer= new Outer();

        Inner inner = outer.new Inner();
        inner.show();


        Outer.Nested nes = new Nested();
        nes.show();

    }
}
