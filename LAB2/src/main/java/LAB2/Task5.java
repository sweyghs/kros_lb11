package LAB2;

import java.util.Scanner;

public class Task5 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.print("Введіть число n для таблиці множення: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
            System.out.print("Введіть число n: ");
        }
        n = scanner.nextInt();

        System.out.println("Таблиця множення для " + n + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }
}