package interveiwQuestions;


class Test22 {
    {
        System.out.println("Hi Priton");
    }
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Finalize called");
    }


    public static void main(String[] args) {
        Test22 t = new Test22();
        t = null;
        System.gc();
        System.out.println("End of main");
    }
}



