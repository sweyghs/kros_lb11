package LAB3.tasks;

import java.util.Arrays;

public final class Array1DTask {

    private Array1DTask() {}

    private static final int N = 9;
    private static final int A = 3;
    private static final int B = -4;
    private static final int I1 = 2;
    private static final int I2 = 7;
    private static final int COMPRESS_MODE = 3;

    public static void run() {
        System.out.println("\nОдновимірний масив");

        int[] x = new int[N];

        for (int i = 0; i < x.length; i++) {
            x[i] = A * i - B;
        }
        print(x, "Початковий масив x (заповнений за формулою 3*i + 4):");

        System.out.println("Мінімальний елемент: " + findMin(x));
        System.out.println("Максимальний елемент: " + findMax(x));
        System.out.println("Сума елементів (foreach): " + calculateSum(x));

        int[] sortedArray = x.clone();
        Arrays.sort(sortedArray);
        print(sortedArray, "Масив після сортування (Arrays.sort):");

        int[] swappedArray = sortedArray.clone();
        swap(swappedArray, I1, I2);
        print(swappedArray, "Після перестановки елементів з індексами " + I1 + " та " + I2 + ":");

        int[] compressedArray = compress(swappedArray, COMPRESS_MODE, 0);
        print(compressedArray, "Стиснення (режим 3 - видалено парні елементи):");

        copyDemo(compressedArray);
    }

    private static void print(int[] array, String title) {
        System.out.println(title);
        System.out.println(Arrays.toString(array));
    }

    private static int findMin(int[] array) {
        int min = array[0];
        for (int value : array) {
            if (value < min) min = value;
        }
        return min;
    }

    private static int findMax(int[] array) {
        int max = array[0];
        for (int value : array) {
            if (value > max) max = value;
        }
        return max;
    }

    private static long calculateSum(int[] array) {
        long sum = 0;
        for (int value : array) {
            sum += value;
        }
        return sum;
    }

    private static void swap(int[] array, int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    private static int[] compress(int[] array, int mode, int threshold) {
        int[] temp = new int[array.length];
        int count = 0;
        for (int value : array) {
            boolean keep = true;
            switch (mode) {
                case 1:
                    if (value < 0) keep = false;
                    break;
                case 2:
                    if (value == 0) keep = false;
                    break;
                case 3:
                    if (value % 2 == 0) keep = false;
                    break;
                case 4:
                    if (value < threshold) keep = false;
                    break;
            }
            if (keep) {
                temp[count++] = value;
            }
        }
        return Arrays.copyOf(temp, count);
    }

    private static void copyDemo(int[] original) {
        System.out.println("\nДЕМО КОПІЮВАННЯ МАСИВІВ");
        System.out.println("Оригінальний масив (original): " + Arrays.toString(original));

        int[] refCopy = original;
        System.out.println("1. Присвоєння (refCopy = original): це те ж саме посилання.");

        int[] cloneCopy = original.clone();
        System.out.println("2. clone(): " + Arrays.toString(cloneCopy));

        int[] copyOfCopy = Arrays.copyOf(original, original.length);
        System.out.println("3. Arrays.copyOf(): " + Arrays.toString(copyOfCopy));

        int[] systemCopy = new int[original.length];
        System.arraycopy(original, 0, systemCopy, 0, original.length);
        System.out.println("4. System.arraycopy(): " + Arrays.toString(systemCopy));

        if (refCopy.length > 0) {
            refCopy[0] = -999;
        }
        System.out.println("\nПісля зміни refCopy[0] = -999:");
        System.out.println("original (змінився, бо refCopy вказує на нього): " + Arrays.toString(original));
        System.out.println("clone (не змінився): " + Arrays.toString(cloneCopy));
        System.out.println("Arrays.copyOf (не змінився): " + Arrays.toString(copyOfCopy));
        System.out.println("System.arraycopy (не змінився): " + Arrays.toString(systemCopy));

        // Перевірка рівності
        System.out.println("\nПеревірка Arrays.equals():");
        System.out.println("original vs clone: " + Arrays.equals(original, cloneCopy));
        System.out.println("copyOf vs systemCopy: " + Arrays.equals(copyOfCopy, systemCopy));
    }
}