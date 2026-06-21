package interveiwQuestions;

class Parent {
    static { System.out.println("Parent static"); }
    { System.out.println("Parent instance"); }
    Parent() { System.out.println("Parent constructor"); }


    public  void show(){
        System.out.println("Message From Parent");
    }

    public  void showDataParent(){
        System.out.println("Data From Parent");
    }


}

class Child extends Parent {
    static { System.out.println("Child static"); }
    { System.out.println("Child instance"); }
    Child() { System.out.println("Child constructor"); }


    public void show(){
        System.out.println("Message From Child");
    }

    public void showDataChild(){
        System.out.println("Data From Child");
    }

}

class Test4{
    public static void main(String[] args) {

        Parent p = new Child();
        p.show();
        p.showDataParent();
        System.out.println("**********************************************");
        Parent p1 = new Child();
        p1.show();
        p1.showDataParent();

        System.out.println("**********************************************");
        Child ch = new Child();
        ch.show();
        ch.showDataChild();
        ch.showDataParent();

    }
}


