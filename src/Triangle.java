package src;

public class Triangle extends Shape {

    private float sideA;
    private float sideB;
    private float sideC;

    public Triangle(float sideA, float sideB, float sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public float calculateArea() {
        float s = (sideA + sideB + sideC) / 2.0f;
        return (float) Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public float calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public String getName() {
        return "Triangle";
    }
}
