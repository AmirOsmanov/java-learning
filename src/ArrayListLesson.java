import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListLesson {
    static Scanner scanner = new Scanner(System.in);
    public static void namesList() {
        ArrayList<String> names = new ArrayList<>();

        names.add("Amir");
        names.add("Abdullah");
        names.add("Kelbihan");

        System.out.println(names);
        System.out.println(names.get(0));
        System.out.println(names.get(names.size() - 1));
    }

    public static void numbersList() {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            numbers.add(i);
        }

        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }
    }

    public static void wordsList() {
        ArrayList<String> words = new ArrayList<>();
        words.add("first");
        words.add("Second");
        words.add("Third");

        words.set(1, "fourth");
        words.remove(2);
        System.out.println(words);
    }

    public static void numbersSum() {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            numbers.add(i);
        }
        int sum = 0;
        for (int i = 0; i < numbers.size(); i++) {
            sum += numbers.get(i);
        }
        System.out.println(sum);
    }

    public static void inputNames() {
        ArrayList<String> names = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            System.out.println("Введите слово: ");
            names.add(scanner.nextLine());
        }

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }
    }
}
