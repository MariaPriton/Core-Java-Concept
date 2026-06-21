package interveiwQuestions;

public class Test13 {
    static int x = 0;
    int y = 0;
    Test13() { x++; y++; }
    public static void main(String[] args) {
        Test13 a = new Test13();
        Test13 b = new Test13();
        Test13 c = new Test13();
        System.out.println(a.x + " " + a.y);
        System.out.println(b.x + " " + b.y);
        System.out.println(c.x + " " + c.y);

    }
}

