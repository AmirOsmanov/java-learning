public class Circle extends Shape implements Resizable {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        if (radius <= 0) throw new IllegalArgumentException("radius must be positive");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("factor must be positive");
        this.radius *= factor;
    }
}
