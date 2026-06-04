import java.util.List;

public abstract class Shape {

    private final String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }

    public abstract double calculateArea();

    public String describe() {
        return (getColor() + " " + getClass().getSimpleName() + ", площадь: " + String.format("%.2f", calculateArea()));
    }

    public static void printAll(List<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape.describe());
        }
    }
}