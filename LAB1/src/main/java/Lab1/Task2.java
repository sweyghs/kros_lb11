package Lab1;

import java.util.Scanner;

public class Task2 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double R;

        while (true) {
            System.out.print("Введіть радіус R: ");
            if (scan.hasNextDouble()) {
                R = scan.nextDouble();
                if (R > 0) {
                    break;
                }
            }
            System.out.println("Помилка: радіус має бути додатним числом.");
            scan.next();
        }

        double length = 2 * Math.PI * R;

        System.out.printf("Довжина кола = %.4f\n", length);
    }
}