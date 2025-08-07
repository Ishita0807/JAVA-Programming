class Vehicle {
    void display() {
        System.out.println("Vehicle class");
    }
}

class Bike extends Vehicle {
    void display() {
        super.display(); // Calls the display method of the superclass (Vehicle)
        System.out.println("Bike class");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.display(); // -> Vehicle class

        Bike b = new Bike();
        b.display(); // -> Bike class
    }
}