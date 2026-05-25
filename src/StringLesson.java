import java.util.Scanner;

public class StringLesson {
    static Scanner scanner = new Scanner(System.in);

    public static void stringFirstAndLastChar() {
        String a = "Java Programming";
        System.out.println(a.length());
        System.out.println(a.charAt(0));
        System.out.println(a.charAt(a.length() - 1));
    }

    public static void stringUpperAndLower() {
        String a = "Telegram";
        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());
    }

    public static void stringCheker() {
        String a = "I love Java";
        System.out.println(a.contains("Java"));
        String b = a.replace("Java", "Backend");
        System.out.println(b);
    }

    public static void subStringViewer() {
        String a = "Developer";
        System.out.println(a.substring(0, 4));
        System.out.println(a.substring(a.length() - 3));
    }

    public static void inputStringMethods() {
        System.out.print("Введите строку: ");
        String a = scanner.nextLine();
        System.out.println(a.length());
        System.out.println(a.charAt(0));
        System.out.println(a.toUpperCase());
    }
}
