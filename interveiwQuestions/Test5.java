package interveiwQuestions;

class Test5 {
    static int x = 10;
    static { x = 20; System.out.println(x); }
    public static void main(String[] args) {
        System.out.println(x);
    }
}

