package lab4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    private static final String BOX_VALUE = "Узагальнення Варіант 9";
    private static final long PAIR_KEY = 9876543210L;
    private static final double PAIR_VALUE = 3.1415926535;

    public static void main(String[] args) {
        System.out.println("ЛР4: Узагальнені типи (Варіант 9)\n");

        demoGenericClass_Box();
        demoGenericClass_Pair();
        demoGenericMethod_PrintArray();
        demoGenericMethod_Max();
        demoBoundedTypes();
        demoWildcards();
        demoCompileTimeSafety();
        demoTypeErasure();

        System.out.println("\nПрограма завершена");
    }

    private static void demoGenericClass_Box() {
        System.out.println("1) Узагальнений клас: Box<T>");
        Box<String> box = new Box<>();
        box.set(BOX_VALUE);
        System.out.println("  " + box);
        System.out.println("  box.get() = " + box.get());
        System.out.println();
    }

    private static void demoGenericClass_Pair() {
        System.out.println("2) Узагальнений клас: Pair<K,V>");
        Pair<Long, Double> pair = new Pair<>(PAIR_KEY, PAIR_VALUE);
        System.out.println("  " + pair);
        System.out.println("  pair.getKey() = " + pair.getKey());
        System.out.println("  pair.getValue() = " + pair.getValue());
        System.out.println();
    }

    private static void demoGenericMethod_PrintArray() {
        System.out.println("3) Узагальнений метод: printArray(T[])");
        String[] array = {"Java", "Узагальнення", "Компіляція", "Безпека"};
        Utils.printArray(array, "  Вміст масиву:");
        System.out.println();
    }

    private static void demoGenericMethod_Max() {
        System.out.println("4) Узагальнений метод з обмеженням: max(List<T>)");
        List<String> words = Arrays.asList("бета", "альфа", "гамма");
        String maxWord = Utils.max(words);
        System.out.println("  Список = " + words);
        System.out.println("  Максимум = " + maxWord + " (лексикографічно)");
        System.out.println();
    }

    private static void demoBoundedTypes() {
        System.out.println("5) Обмежені типи: NumericStats<T extends Number>");
        List<Integer> nums = Arrays.asList(10, 25, 3, 42, 15);
        NumericStats<Integer> stats = new NumericStats<>(nums);
        System.out.println("  Числа = " + nums);
        System.out.println("  Сума = " + stats.sum());
        System.out.println("  Середнє = " + stats.average());
        System.out.println("  Мінімум = " + stats.min());
        System.out.println("  Максимум = " + stats.max());
        System.out.println();
    }

    private static void demoWildcards() {
        System.out.println("6) Wildcards: ?, ? extends, ? super");

        List<String> names = Arrays.asList("Іван", "Анна", "Олег");
        WildcardDemo.printUnknownList(names);
        System.out.println();

        List<Double> doubles = Arrays.asList(3.14, 2.71, 1.41);
        WildcardDemo.printNumbers(doubles);
        System.out.println();

        List<Number> target = new ArrayList<>();
        WildcardDemo.addIntegers(target);
        System.out.println();
    }

    private static void demoCompileTimeSafety() {
        System.out.println("7) Компіляційна типобезпечність (приклади)");

        Box<String> box = new Box<>();
        box.set("OK");
        System.out.println("  Box<String> приймає тільки String.");

        Pair<Long, Double> pair = new Pair<>(1L, 3.14);
        System.out.println("  Pair<Long,Double> створено: " + pair);

        List<String> list = new ArrayList<>();
        list.add("A");
        System.out.println("  List<String> не може зберігати Integer (захист компілятора).");
        System.out.println();
    }

    private static void demoTypeErasure() {
        System.out.println("8) Стирання типів");
        ErasureDemo.run();
        System.out.println();
    }
}