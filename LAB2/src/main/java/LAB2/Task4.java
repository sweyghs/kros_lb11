package LAB2;

import java.util.Scanner;

public class Task4 {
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

        String result = (number > 0) ? "yes" : "no";
        System.out.println("Результат: " + result);

        System.out.println("(yes - число додатне, no - число від'ємне або нуль)");
    }
}