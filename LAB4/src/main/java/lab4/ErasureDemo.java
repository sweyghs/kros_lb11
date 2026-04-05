package lab4;

import java.util.ArrayList;
import java.util.List;

public final class ErasureDemo {
    private ErasureDemo() {}

    public static void run() {
        System.out.println("Демонстрація Type Erasure (стирання типів)");

        List<String> stringList = new ArrayList<>();
        List<Integer> integerList = new ArrayList<>();
        List<Double> doubleList = new ArrayList<>();

        stringList.add("hello");
        integerList.add(123);
        doubleList.add(3.14);

        System.out.println("1. Класи в runtime (після компіляції):");
        System.out.println("   stringList.getClass() = " + stringList.getClass().getName());
        System.out.println("   integerList.getClass() = " + integerList.getClass().getName());
        System.out.println("   doubleList.getClass() = " + doubleList.getClass().getName());
        System.out.println("   stringList.getClass() == integerList.getClass() ? " +
                (stringList.getClass() == integerList.getClass()));

        System.out.println("2. instanceof List<String> - заборонено компілятором");
        System.out.println("3. Не можна створити масив параметризованого типу:");
        System.out.println("   List<String>[] array = new ArrayList<String>[10]; // ПОМИЛКА");
    }
}