public class Circle extends Shape implements Resizable {
    private double radius;

    public Circle(String shapeName, double radius) {
        super(shapeName);
        this.radius = radius;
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
