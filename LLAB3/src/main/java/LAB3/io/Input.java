package LAB3.io;

import java.util.Scanner;

public final class Input {
    private static final Scanner SC = new Scanner(System.in);

    private Input() {}

    public static int readInt(String prompt) {
        System.out.print(prompt);
        while (!SC.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            SC.next();
            System.out.print(prompt);
        }
        return SC.nextInt();
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!SC.hasNextDouble()) {
            System.out.println("Помилка: введіть число.");
            SC.next();
            System.out.print(prompt);
        }
        return SC.nextDouble();
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return SC.next();
    }
}