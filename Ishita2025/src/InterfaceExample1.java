interface Shape {
    public void area(); // Checked
    public void perimeter(); // Checked
}

class Square implements Shape {
    @Override
    public void area() {
        System.out.println("Square area calculation.");
    }

    @Override
    public void perimeter() {
        System.out.println("Square perimeter calculation.");
    }
}

class Circle implements Shape {
    @Override
    public void area() {
        System.out.println("Circle area calculation.");
    }

    @Override
    public void perimeter() {
        System.out.println("Circle perimeter calculation.");
    }
}

public class InterfaceExample1 {
    public static void main(String[] args) {
        Shape sq = new Square();
        sq.area();
        sq.perimeter();

        Shape cr = new Circle();
        cr.area();
        cr.perimeter();

        Circle cr1 = new Circle();
        cr1.area();
        cr1.perimeter();
    }
}

