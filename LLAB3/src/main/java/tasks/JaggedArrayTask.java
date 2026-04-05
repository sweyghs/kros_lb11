package LAB3.tasks;

public final class JaggedArrayTask {

    private JaggedArrayTask() {}

    private static final int JAG_ROWS = 5;
    private static final int JAG_BASE = 2;

    public static void run() {
        System.out.println("\nІррегулярний (jagged) масив");

        int[][] jagged = new int[JAG_ROWS][];

        for (int i = 0; i < jagged.length; i++) {

            int length = JAG_BASE + (i % 3);
            jagged[i] = new int[length];

            for (int k = 0; k < jagged[i].length; k++) {
                jagged[i][k] = (i + 1) * 100 + (k + 1);
            }
        }

        System.out.println("Іррегулярний масив:");
        for (int i = 0; i < jagged.length; i++) {
            System.out.print("Рядок " + i + " (довжина " + jagged[i].length + "): ");
            for (int val : jagged[i]) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}