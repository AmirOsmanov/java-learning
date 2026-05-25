public class Car {
    private String brand;
    private String color;
    private int year;

    public Car () {
        this("Unknown", "Unknown", 0);
    }

    public Car (String brand) {
        this(brand, "Unknown", 0);
    }

    public Car (String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        if (year >= 1900) {
            this.year = year;
        } else {
            System.out.println("Default year was inputted");
            this.year = 0;
        }

    }

    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public int getYear() {
        return year;
    }

    public void introduce() {
        System.out.println("Brand: " + brand + ", Color: " + color + ", Year: " + year);
    }
}
