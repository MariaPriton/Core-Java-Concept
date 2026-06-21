package interveiwQuestions;


class Test19 {
    static int x = 0;
    int y = 0;

    Test19() { x++; y++; }

    public static void main(String[] args) {
        Test19 a = new Test19();
        Test19 b = new Test19();
        System.out.println(a.x + " " + a.y);
        System.out.println(b.x + " " + b.y);
    }
}
