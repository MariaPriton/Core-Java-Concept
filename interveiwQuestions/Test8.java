package interveiwQuestions;


class Test8 {
    static { System.out.print("A "); }
    { System.out.print("B "); }
    Test8() { System.out.print("C "); }
    public static void main(String[] args) {
        new Test8(); new Test8();
    }
}
