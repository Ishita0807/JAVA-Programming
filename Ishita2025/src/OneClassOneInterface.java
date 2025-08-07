class Sample1 { // "minor project"
    void display1() {
        System.out.println("Display1");
    }
}

interface SampleInterface { // "major project rules"
    public void display2();
}

class Example extends Sample1 implements SampleInterface { // "main project"
    @Override
    public void display2() {
        System.out.println("Display2");
    }
}

public class OneClassOneInterface {
    public static void main(String[] args) {
        Example ex = new Example();
        ex.display1();
        ex.display2();

        SampleInterface obj = new Example();
        obj.display2();
    }
}

/*
Output:
Display1
Display2
Display2
*/