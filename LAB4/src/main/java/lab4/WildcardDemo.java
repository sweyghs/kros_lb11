package lab4;

import java.util.List;

public final class WildcardDemo {
    private WildcardDemo() {}

    public static void printUnknownList(List<?> list) {
        System.out.println("Незв'язаний wildcard List<?>:");
        for (Object x : list) {
            System.out.println("  " + x);
        }
        System.out.println("  (додавання елементів заборонено - помилка компіляції)");
    }

    public static void printNumbers(List<? extends Number> list) {
        System.out.println("Upper-bounded wildcard List<? extends Number>:");
        for (Number n : list) {
            System.out.println("  " + n + " (doubleValue=" + n.doubleValue() + ")");
        }
        System.out.println("  (додавання елементів заборонено - помилка компіляції)");
    }

    public static void addIntegers(List<? super Integer> list) {
        System.out.println("Lower-bounded wildcard List<? super Integer>:");
        System.out.println("  Додаємо числа Integer:");

        list.add(100);
        list.add(200);
        list.add(300);

        System.out.println("  Вміст після додавання:");
        for (Object x : list) {
            System.out.println("    " + x);
        }
    }
}