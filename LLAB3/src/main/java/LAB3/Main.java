package LAB3;

import LAB3.tasks.Array1DTask;
import LAB3.tasks.Array2DTask;
import LAB3.tasks.JaggedArrayTask;
import LAB3.tasks.ArrayObjectTask;

public class Main {
    public static void main(String[] args) {
        System.out.println("Лабораторна робота №3 (Масиви)");

        Array1DTask.run();
        Array2DTask.run();
        JaggedArrayTask.run();
        ArrayObjectTask.run();

        System.out.println("\nВиконання завершено.");
    }
}