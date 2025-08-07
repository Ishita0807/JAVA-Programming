class Parent {
    int a = 10;
    void display() {
        System.out.println("Parent method called.");
    }
}

class Child extends Parent {
    int c = 30;
    void display() {
        System.out.println("Child method called.");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Parent pdj = new Parent();
        System.out.println(pdj.a);
        pdj.display(); // Parent method called.

        Child cdj = new Child();
        System.out.println(cdj.c);
        cdj.display(); // Child method called.

        Parent obj = new Child();
        System.out.println(obj.a);
        obj.display(); // Parent method called.
    }
}