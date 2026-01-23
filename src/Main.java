package src;

class Main {
    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(10.0f, 20.0f), new Circle(5.0f), new Triangle(3.0f, 4.0f, 5.0f)};

        for (Shape shape : shapes) {
            System.out.println("Name: " + shape.getName());
            System.out.println("Perimeter: " + shape.calculatePerimeter());
            System.out.println("Area: " + shape.calculateArea());
            System.out.println("");
        }
    }
}