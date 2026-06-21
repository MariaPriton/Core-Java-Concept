package interveiwQuestions;

class Test7 {
    static int count = 0;
    Test7() { count++; }
    public static void main(String[] args) {
        new Test7();
        new Test7();
        System.out.println(count); // prints 2
    }
}

