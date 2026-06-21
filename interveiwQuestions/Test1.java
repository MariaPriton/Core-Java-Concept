package interveiwQuestions;


class Test1 {

    static void show(Object o) {

        System.out.println("Object");

    }

    static void show(String s) {

        System.out.println("String");
        System.out.println(s);

    }



}

class Test2 {

    static {

        System.out.print("A ");

    }

    {

        System.out.print("B ");

    }

    Test2() {

        System.out.print("C ");

    }

    public static void main(String[] args) {
//        Test1.show(null);
        new Test1();
        var data = new Test2();

        new Test2();

    }

    /*Static Block
Runs once when the class is loaded into memory.
→ Prints A

Instance Initializer Block ({})
Runs every time an object is created, before the constructor.
→ Prints B

Constructor
Runs after the instance initializer.
→ Prints C
Class loads → A

First new Test2():

Instance block → B

Constructor → C

Second new Test2():

Instance block → B

Constructor → C

Final Output:

Code
A B C B C
*/

}


