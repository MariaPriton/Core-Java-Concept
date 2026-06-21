package interveiwQuestions;

class Parent6 {
    {
        System.out.println("Parent Initializer");
    }

    static {
        System.out.println("Parent Static");
    }

    Parent6(){
        System.out.println("Parent Constructer");
    }
    public void show() { System.out.println("Parent show"); }

    public void displayParent() { System.out.println("Parent display"); }
}

class Child6 extends Parent6 {

    static {
        System.out.println("Child Static");
    }

    {
        System.out.println("Child Initializer");
    }

    Child6(){
        System.out.println("Child Constructer");
    }


    public void displayChild() { System.out.println("Child display"); }

//    @Override
//    public void show() { System.out.println("Child show"); }

}



public class Test25 {

    public static void main(String[] args) {
        Parent6 obj = new Child6();
        obj.show();    // ✅ Allowed (declared in Parent) /called child when override
//        obj.displayChild(); // ❌ Compile error (Parent doesn’t know display())
        obj.displayParent();

        Parent6 obj1 = new Child6();
        obj1.show();

        Child6 ch = new Child6();
        ch.displayChild(); //now we can able to access the child method
        ch.displayParent();
    }
}
