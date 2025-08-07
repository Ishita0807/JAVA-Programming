package UserInputPrograms;

public class StaticExample {
    static int count = 0; // Static Member

    StaticExample() {
        count++;
    }

    static void display() {
        System.out.println("Total no of objects: " + count);
    }

    public static void main(String[] args) {
        // Static Method
        StaticExample.display(); // 0

        new StaticExample();
        StaticExample.display(); // 1

        new StaticExample();
        StaticExample.display(); // 2

        // Static Data Member
        System.out.println(StaticExample.count); // 2
        System.out.println(StaticExample.count); // 2
        System.out.println(StaticExample.count); // 2
    }
}
