package Lab1;

import java.util.Scanner;

public class Task3 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double x1, y1, x2, y2;

        System.out.println("Введіть координати точки A:");

        while (true) {
            System.out.print("x1: ");
            if (scan.hasNextDouble()) {
                x1 = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        while (true) {
            System.out.print("y1: ");
            if (scan.hasNextDouble()) {
                y1 = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        System.out.println("Введіть координати точки B:");

        while (true) {
            System.out.print("x2: ");
            if (scan.hasNextDouble()) {
                x2 = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        while (true) {
            System.out.print("y2: ");
            if (scan.hasNextDouble()) {
                y2 = scan.nextDouble();
                break;
            }
            System.out.println("Помилка: введіть дійсне число.");
            scan.next();
        }

        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        System.out.printf("Відстань між точками A і B = %.4f\n", distance);
    }
}