// ШАГ 3. Интерфейс для изменения размера
public interface Resizable {
    // factor = 2.0 → увеличить вдвое, 0.5 → уменьшить вдвое
    void scale(double factor);
}

// ШАГ 4. Реализуй Resizable ТОЛЬКО в Circle и Rectangle
// Triangle — нельзя масштабировать (по условию задачи)
// class Circle extends Shape implements Resizable { ... }
