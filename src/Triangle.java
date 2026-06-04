public class Triangle extends Shape {
    private final double base, height;

    public Triangle(String color, double base, double height) {
        super(color);
        if (base <= 0 || height <= 0) throw new IllegalArgumentException("base and height must be positive");
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}