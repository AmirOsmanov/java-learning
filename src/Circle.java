public class Circle extends Shape implements Resizable {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        if (radius > 0) {
            this.radius = radius;
        }
        else {
            throw new IllegalArgumentException("radius must be positive");
        }
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            this.radius *= factor;
        }
    }
}
