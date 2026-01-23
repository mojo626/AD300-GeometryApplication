package src;

public class Rectangle extends Shape {

    private float width;
    private float length;

    public Rectangle(float width, float length) {
        this.width = width;
        this.length = length;
    }

    @Override
    public float calculateArea() {
        return length * width;
    }

    @Override
    public float calculatePerimeter() {
        return  2 * width + 2 * length;
    }

    @Override
    public String getName() {
        return "Rectangle";
    }
}
