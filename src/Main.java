
public class Main {
    public static void main(String[] args) {
        Car car1 = new Car();
        Car car2 = new Car("Mercedes");
        Car car3 = new Car("BMW", "Black", 2023);
        car1.introduce();
        car2.introduce();
        car3.introduce();

        Person person1 = new Person();
        Person person2 = new Person("Antony");
        Person person3 = new Person("Robert", 33);
        person1.introduce();
        person2.introduce();
        person3.introduce();

        Book book1 = new Book();
        Book book2 = new Book("Lord of the rings");
        Book book3 = new Book("Fight Club", "Chuck Palahniuk");
        book1.introduce();
        book2.introduce();
        book3.introduce();

    }
}