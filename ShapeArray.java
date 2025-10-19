public class ShapeArray {
    public static void main(String[] args) {
        // Create an array to hold different shapes
        Shape[] shapeArray = new Shape[3];

        // Instantiate one of each shape
        shapeArray[0] = new Triangle(3, 4, 5);
        shapeArray[1] = new Circle(5);
        shapeArray[2] = new Rectangle(4, 6);

        // Loop through array and print results
        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}