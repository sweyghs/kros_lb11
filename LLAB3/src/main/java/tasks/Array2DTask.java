package LAB3.tasks;

public final class Array2DTask {

    private Array2DTask() {}

    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int ROW1 = 0;
    private static final int ROW2 = 3;
    private static final int COL1 = 1;
    private static final int COL2 = 4;

    public static void run() {
        System.out.println("\nДвовимірний масив");

        int[][] matrix = new int[ROWS][COLS];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = (i + 1) * 10 + (j + 1);
            }
        }
        print(matrix, "Початкова матриця:");

        swapRows(matrix, ROW1, ROW2);
        print(matrix, "Після обміну рядків " + ROW1 + " та " + ROW2 + ":");

        swapCols(matrix, COL1, COL2);
        print(matrix, "Після обміну стовпців " + COL1 + " та " + COL2 + ":");
    }

    private static void print(int[][] matrix, String title) {
        System.out.println(title);
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    private static void swapRows(int[][] matrix, int row1, int row2) {
        int[] temp = matrix[row1];
        matrix[row1] = matrix[row2];
        matrix[row2] = temp;
    }

    private static void swapCols(int[][] matrix, int col1, int col2) {
        for (int[] row : matrix) {
            int temp = row[col1];
            row[col1] = row[col2];
            row[col2] = temp;
        }
    }
}