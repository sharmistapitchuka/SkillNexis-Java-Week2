
interface Shape {
    double area();
    double perimeter();
}

class Rectangle implements Shape {
    double length = 10;
    double breadth = 5;

    public double area() {
        return length * breadth;
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape s = new Rectangle();

        System.out.println("Area: " + s.area());
        System.out.println("Perimeter: " + s.perimeter());
    }
}
