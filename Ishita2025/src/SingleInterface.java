

interface ParentInterface {
    public void displayP();
}

interface ChildInterface extends ParentInterface {
    public void displayC();
}

/*
class -> class   implements
interface -> class   extends
interface -> interface  extends
*/

class Demo implements ChildInterface {
    @Override
    public void displayP() {
        System.out.println("Parent Interface");
    }

    @Override
    public void displayC() {
        System.out.println("Child Interface");
    }
}

public class SingleInterface {
    public static void main(String[] args) {
       

        Demo d = new Demo();
        d.displayP();
        d.displayC();
    }
}

/*
Output:
Parent Interface
Child Interface
*/