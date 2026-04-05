package LAB2;

import java.util.Scanner;

public class Task2 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int number;

        System.out.print("Введіть ціле число: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
            System.out.print("Введіть ціле число: ");
        }
        number = scanner.nextInt();

        if (number >= 10 && number <= 20) {
            System.out.println("Число " + number + " належить відрізку [10;20]");
        } else {
            System.out.println("Число " + number + " НЕ належить відрізку [10;20]");
        }
    }
}