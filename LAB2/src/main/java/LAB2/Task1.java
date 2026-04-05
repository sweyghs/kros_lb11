package LAB2;

import java.util.Scanner;

public class Task1 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        double x;

        System.out.print("Введіть x: ");

        while (!scanner.hasNextDouble()) {
            System.out.println("Помилка: введіть дійсне число.");
            scanner.next();
            System.out.print("Введіть x: ");
        }
        x = scanner.nextDouble();

        if (x > 0) {
            double y = Math.sqrt(x);
            System.out.println("√" + x + " = " + y);
        } else {
            System.out.println("Умова x > 0 не виконана. Корінь не обчислюється.");
        }
    }
}