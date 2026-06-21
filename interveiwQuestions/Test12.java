package interveiwQuestions;


interface Hello { void say(); }
class Test12 {
    public static void main(String[] args) {
        Hello h = new Hello() {
            public void say() { System.out.println("Hi"); }
        };
        h.say();
    }
}
