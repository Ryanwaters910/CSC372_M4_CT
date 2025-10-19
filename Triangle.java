public class Triangle extends Shape {
    private double side1, side2, side3;

    // Constructor
    public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // Implement area() using Heron's formula
    @Override
    public double area() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    // Implement perimeter() method
    @Override
    public double perimeter() {
        return side1 + side2 + side3;
    }

    // toString method
    @Override
    public String toString() {
        return String.format("Triangle - Area: %.2f, Perimeter: %.2f", area(), perimeter());
    }
}