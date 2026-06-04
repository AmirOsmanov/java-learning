import java.util.List;

// ШАГ 1. Создай абстрактный класс Shape
public abstract class Shape {

    private final String color; // цвет фигуры

    // конструктор — реализуй сам
    public Shape(String color) {
        this.color = color;
    }

    // геттер для color — реализуй сам
    public String getColor() {
        return this.color;
    }

    // абстрактный метод — каждая фигура считает площадь по-своему
    public abstract double calculateArea();

    // шаблонный метод — использует calculateArea() (полиморфизм!)
    // должен вернуть: "Синий Circle, площадь: 78.54"
    public String describe() {
        // напиши реализацию
        // подсказка: getClass().getSimpleName() вернёт "Circle"
        return (getColor() + " " + getClass().getSimpleName() + ", площадь: " + String.format("%.2f", calculateArea()));
    }

    public static void printAll(List<Shape> shapes) {
        // пройди по списку и вызови describe() у каждой фигуры
        // (полиморфизм — метод один, а поведение разное)
        for (Shape shape : shapes) {
            System.out.println(shape.describe());
        }
    }
}