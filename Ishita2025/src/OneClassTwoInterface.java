/*
Inheritance vs Interface:
1. For Inheritance we use extends.
2. For Interface we use implements.
3. We can write abstract method with in Inheritance.
   We can write abstract method only in Interface.
4. Multiple Inheritance Java does not support.
   Multiple Interface Java supports.
*/

interface MyInterface1 {
    public void display1();
}

interface MyInterface2 {
    public void display2();
}

class Sample implements MyInterface1, MyInterface2 {
    @Override
    public void display1() {
        System.out.println("Interface-1 display implemented");
    }

    @Override
    public void display2() {
        System.out.println("Interface-2 display implemented");
    }

    
}

public class OneClassTwoInterface {
    public static void main(String[] args) {
        MyInterface1 obj1 = new Sample();
        obj1.display1(); // obj1.display1();

        MyInterface2 obj2 = new Sample();
        obj2.display2(); // obj2.display2();
    }
}

