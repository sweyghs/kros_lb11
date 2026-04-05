package LAB3.tasks;

import LAB3.model.StudentRecord;
import java.util.Arrays;

public final class ArrayObjectTask {

    private ArrayObjectTask() {}

    private static final int STUDENTS_COUNT = 6;
    private static final int GRADE_BASE = 75;

    public static void run() {
        System.out.println("\nМасив об'єктів StudentRecord");

        StudentRecord[] students = new StudentRecord[STUDENTS_COUNT];

        for (int i = 0; i < students.length; i++) {
            String name = "V9_Student_" + (i + 1);
            int grade = GRADE_BASE + (i % 5);
            students[i] = new StudentRecord(name, grade);
        }

        System.out.println("Список студентів:");
        System.out.println(Arrays.toString(students));

        StudentRecord best = findBestStudent(students);
        System.out.println("\nСтудент з максимальною оцінкою: " + best);
    }

    private static StudentRecord findBestStudent(StudentRecord[] students) {
        StudentRecord best = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getGrade() > best.getGrade()) {
                best = students[i];
            }
        }
        return best;
    }
}