interface MyInterface {
    public void method1(); // abstract method
    public void method2(); // abstract method
}

/*
NOT ALLOWED
public class Display implements MyInterface {
    public void method1() {
        System.out.println("hello");
    }
    public void method2() {
        System.out.println("null");
    }
}
*/

// "Is MyInterface"
// In MyInterface,
// we have defined two abstract methods.
// Abstract methods is method without any body/definition.

class Demo implements MyInterface {
    // Methods declared in an interface are by default public and abstract.
    // So, we must implement both the methods.
    @Override
    public void method1() { // "public" modifier is important
        System.out.println("Method1 implemented");
    }

    @Override
    public void method2() {
        System.out.println("Method2 implemented");
    }

    // Non-abstract (normal) method
    public void display() {
        System.out.println("Display Method : Non-abstract");
    }
}