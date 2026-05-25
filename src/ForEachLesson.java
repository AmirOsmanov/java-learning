import java.util.ArrayList;
import java.util.Scanner;

public class ForEachLesson {
    static Scanner scanner = new Scanner(System.in);

    public static void arrayEnum() {
        int[] numbers = {10, 20, 30, 40, 50};
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    public static void namesList() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Amir");
        names.add("Abdul");
        names.add("Han");
        names.add("Ahmed");

        for (String name : names) {
            System.out.println(name);
        }
    }

    public static void arraySum() {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println(sum);
    }

    public static void listEvenCheck() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);

        for (Integer number : numbers) {
            if (number % 2 == 0) {
                System.out.println(number);
            }
        }
    }

    public static void listInput() {
        ArrayList<String> words = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            System.out.println("Введите слово " + i + ":");
            words.add(scanner.nextLine());
        }

        for (String word : words) {
            System.out.println(word);
        }
    }
}
