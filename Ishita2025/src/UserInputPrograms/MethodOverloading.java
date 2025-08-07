package UserInputPrograms;

public class MethodOverloading {
    void display() {
        System.out.println("0 Parameter");
    }

    void display(int a) {
        System.out.println("1 Parameter passed: " + a);
    }

    void display(String s) {
        System.out.println("1 Parameter passed: " + s);
    }

    void display(int a, String s) {
        System.out.println("2 Parameters passed: int, String");
    }

    void display(String s, int a) {
        System.out.println("2 Parameters passed: String, int");
    }

    public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();

        obj.display();                   
        obj.display(10);                
        obj.display("Classroom");       
        obj.display(10, "Classroom");   
        obj.display("Classroom", 20);   
    }
}
