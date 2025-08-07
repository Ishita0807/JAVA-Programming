package InterfaceExamples;

interface Parent1 {
    public void displayP1();
}

interface Parent2 {
    public void displayP2();
}

interface Child extends Parent1, Parent2 {
    public void displayC();
}

class Demo implements Child {
    @Override
    public void displayP1() {
        System.out.println("Parent1 Interface");
    }

    @Override
    public void displayP2() {
        System.out.println("Parent2 Interface");
    }

    @Override
    public void displayC() {
        System.out.println("Child Interface");
    }
}

public class MultipleInterfaceExample {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.displayP1();
        obj.displayP2();
        obj.displayC();
    }
}

