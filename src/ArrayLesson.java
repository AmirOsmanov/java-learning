import java.util.Scanner;

public class ArrayLesson {
    static Scanner scanner = new Scanner(System.in);

    public static void arrayView() {
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println(numbers[0]);
        System.out.println(numbers[4]);
    }

    public static void arrayPrinter() {
        int[] numbers = {1, 2, 3, 4, 5};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }

    public static void arrayCalculator() {
        int[] numbers = {10, 20, 50, 80, 75};
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        System.out.println(sum);
    }

    public static void namesPrinter() {
        String[] names = {"Eric", "John", "Alice"};
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
    }

    public static void emptyArray() {
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i + 1;
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
