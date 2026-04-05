package LAB2;

import java.util.Scanner;

public class Task6 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int number;

        System.out.println("Введіть числа (для завершення введіть число > 100):");

        do {
            System.out.print("Введіть число: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Помилка: введіть ціле число.");
                scanner.next();
                System.out.print("Введіть число: ");
            }
            number = scanner.nextInt();

            if (number > 100) {
                System.out.println("Введено число > 100. Завершення введення.");
                break;
            }

            System.out.println("Ви ввели: " + number);

        } while (true);
    }
}