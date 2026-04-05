package Lab1;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {

            System.out.println("\nЛАБОРАТОРНА РОБОТА 1: Варіант 9");
            System.out.println("1 - Завдання 1 (x² + y²)");
            System.out.println("2 - Завдання 2 (Довжина кола)");
            System.out.println("3 - Завдання 3 (Відстань між точками)");
            System.out.println("4 - Завдання 4 (a⁷ тільки множенням)");
            System.out.println("5 - Завдання 5 (Найменша цифра числа)");
            System.out.println("0 - Вихід");
            System.out.print("Введіть номер завдання: ");

            if (!scan.hasNextInt()) {
                System.out.println("Помилка: введіть ціле число.");
                scan.next();
                continue;
            }

            int choice = scan.nextInt();

            if (choice == 0) {
                System.out.println("Програма завершена.");
                break;
            }

            switch (choice) {
                case 1:
                    Task1.run();
                    break;
                case 2:
                    Task2.run();
                    break;
                case 3:
                    Task3.run();
                    break;
                case 4:
                    Task4.run();
                    break;
                case 5:
                    Task5.run();
                    break;
                default:
                    System.out.println("Помилка: неправильний вибір. Введіть число від 0 до 5.");
            }
        }

        scan.close();
    }
}