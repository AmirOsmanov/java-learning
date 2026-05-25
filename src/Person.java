public class Person {
    private String name;
    private int age;

    public Person() {
        this("Unknown", 0);
    }

    public Person (String name) {
        this(name, 0);
    }

    public Person (String name, int age) {
        this.name = name;
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Default age was inputted");
            this.age = 0;
        }

    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    public void introduce() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
