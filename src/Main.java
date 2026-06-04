import java.util.List;

public class Main {
    public static void main(String[] args) {

        Circle circle = new Circle("Circle", 5.0);
        Rectangle rectangle = new Rectangle("Rectangle", 10.0, 4.0);
        Triangle triangle = new Triangle("Triangle", 12.0, 6.0);

        circle.scale(5.0);

        List<Shape> shapes = List.of(circle, rectangle, triangle);

        // ШАГ 5. Метод для вывода всех фигур
        Shape.printAll(shapes);

    }
}