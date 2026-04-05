package Lab1;

import java.util.Scanner;

public class Task5 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        int N;

        while (true) {
            System.out.print("Введіть ціле число N: ");
            if (scan.hasNextInt()) {
                N = scan.nextInt();
                break;
            }
            System.out.println("Помилка: введіть ціле число.");
            scan.next();
        }

        int temp = Math.abs(N);
        int minDigit = 9;

        if (temp == 0) {
            minDigit = 0;
        } else {
            while (temp > 0) {
                int digit = temp % 10;
                if (digit < minDigit) {
                    minDigit = digit;
                }
                temp /= 10;
            }
        }

        System.out.println("Найменша цифра числа " + N + " = " + minDigit);
    }
}