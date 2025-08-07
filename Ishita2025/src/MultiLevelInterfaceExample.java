package InterfaceExamples;

interface GrandParentInterface {
    public void displayG();
}

interface ParentInterface extends GrandParentInterface {
    public void displayP();
}

interface ChildInterface extends ParentInterface {
    public void displayC();
}

/*
class -> class   extends
interface -> interface  extends
class -> interface  implements
interface -> class   extends   // NOT ALLOWED
*/

class Demo implements ChildInterface {
    public void displayG() {
        System.out.println("GrandParent Interface");
    }

    public void displayP() {
        System.out.println("Parent Interface");
    }

    public void displayC() {
        System.out.println("Child Interface");
    }
}

public class MultiLevelInterfaceExample {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.displayG();
        obj.displayP();
        obj.displayC();
    }
}

/*
Output:
GrandParent Interface
Parent Interface
Child Interface
*/