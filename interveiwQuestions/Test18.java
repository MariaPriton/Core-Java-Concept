package interveiwQuestions;


class Test18 extends Thread {
    public void run() {
        System.out.println("Run method");
    }

    public static void main(String[] args) {
        Test18 t = new Test18();
        t.run();
        t.start();
    }
}
