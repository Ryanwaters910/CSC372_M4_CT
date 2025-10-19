public class Rectangle extends Shape {
    private double width;
    private double length;

    // Constructor
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    // Implement area() method
    @Override
    public double area() {
        return width * length;
    }

    // Implement perimeter() method
    @Override
    public double perimeter() {
        return 2 * (width + length);
    }

    // toString method
    @Override
    public String toString() {
        return String.format("Rectangle - Area: %.2f, Perimeter: %.2f", area(), perimeter());
    }
}