package Lab1;

import java.util.Scanner;

public class Task4 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double a;

        // Введення числа a
        while (true) {
            System.out.print("Введіть a: ");
            if (scan.hasNextDouble()) {
                a = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        double a2 = a * a;
        double a4 = a2 * a2;
        double a6 = a4 * a2;
        double a7 = a6 * a;

        System.out.println("a⁷ = " + a7);
    }
}