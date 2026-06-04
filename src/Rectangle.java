class Rectangle extends Shape implements Resizable {
    private double width, height;
    // конструктор + calculateArea() = width * height

    public Rectangle(String shapeName, double width, double height) {
        super(shapeName);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            this.width *= factor;
            this.height *= factor;
        }
    }
}