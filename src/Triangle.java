public class Triangle extends Shape {
    private final double base, height;
    // конструктор + calculateArea() = 0.5 * base * height

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}