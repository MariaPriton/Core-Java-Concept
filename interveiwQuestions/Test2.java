package interveiwQuestions;

class Test3 {
    static int x = 10;
    static { System.out.println("Static block"); }
    { System.out.println("Instance block"); }
    Test3() { System.out.println("Constructor"); }
    public static void main(String[] args) {
        new Test3();
        new Test3();
    }
}
