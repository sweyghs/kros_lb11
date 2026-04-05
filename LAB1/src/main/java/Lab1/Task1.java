package Lab1;

import java.util.Scanner;

public class Task1 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double x, y;

        while (true) {
            System.out.print("Введіть x: ");
            if (scan.hasNextDouble()) {
                x = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        while (true) {
            System.out.print("Введіть y: ");
            if (scan.hasNextDouble()) {
                y = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        double A = x * x + y * y;
        System.out.printf("Результат A = %.4f\n", A);
    }
}