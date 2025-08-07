class Grandfather {
    int a = 10;
    void display() {
        System.out.println("Grand Father");
    }
}

class Father extends Grandfather {
    int f = 20;
    void display() {
        System.out.println("Father");
    }
}

class Son extends Father {
    int s = 30;
    void display() {
        System.out.println("Son");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Grandfather x = new Grandfather();
        x.display();
        System.out.println(x.a);

        Father y = new Father();
        y.display();
        System.out.println(y.f);
        System.out.println(y.a);

        Son z = new Son();
        z.display();
        System.out.println(z.s);
        System.out.println(z.f);
        System.out.println(z.a);
    }
}