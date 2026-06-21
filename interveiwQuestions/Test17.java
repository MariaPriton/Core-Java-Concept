package interveiwQuestions;


class Test17 {
    static {
        System.out.println("Static block");
        if (true) throw new RuntimeException("Error in static block");
    }

    public static void main(String[] args) {
        System.out.println("Main method");
    }
}
