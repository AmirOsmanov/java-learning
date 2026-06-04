public class Rectangle extends Shape implements Resizable {
    private double width, height;

    public Rectangle(String color, double width, double height) {
        super(color);
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("width and height must be positive");
        this.width = width;
        this.height = height;


    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("factor must be positive");
        this.width *= factor;
        this.height *= factor;
    }
}