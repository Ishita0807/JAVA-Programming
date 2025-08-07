class BaseClass {
    int v = 10;
    void display() {
        System.out.println("Base Class");
    }
}

class SubClass1 extends BaseClass {
    int b = 20;
    void xc() {
        System.out.println("Sub Class - 1");
    }
}

class SubClass2 extends BaseClass {
    int xc2 = 30;
    void xc(int n) { // Note: The image shows a parameter 'n' here, but it's not used in the method body.
        System.out.println("sub class - 2");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {
        BaseClass objb = new BaseClass();
        objb.display();
        System.out.println(objb.v);

        
        BaseClass objc = new BaseClass();
        objc.display();
        System.out.println(objc.v);

        SubClass1 obj1 = new SubClass1();
        obj1.xc();
        System.out.println(obj1.v);
        obj1.display();
        
        obj1.xc();
        System.out.println(obj1.b);
        obj1.display();
        obj1.xc();

        
        SubClass2 objc2 = new SubClass2();
        objc2.xc(30); 
        System.out.println(objc2.xc2); 
        System.out.println(objc2.v);
        objc2.display(); 
    }
}