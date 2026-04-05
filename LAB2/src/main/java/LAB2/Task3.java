package LAB2;

import java.util.Scanner;

public class Task3 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int seasonNumber;

        System.out.print("Введіть номер пори року (1-4): ");

        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
            System.out.print("Введіть номер пори року (1-4): ");
        }
        seasonNumber = scanner.nextInt();

        switch (seasonNumber) {
            case 1 -> System.out.println("Зима");
            case 2 -> System.out.println("Весна");
            case 3 -> System.out.println("Літо");
            case 4 -> System.out.println("Осінь");
            default -> System.out.println("Помилка: невірний номер пори року (введіть 1-4)");
        }
    }
}