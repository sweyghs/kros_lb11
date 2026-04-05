package LAB3.model;

import java.util.Objects;

public class StudentRecord {
    private final String name;
    private final int grade;

    public StudentRecord(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "StudentRecord{name='" + name + "', grade=" + grade + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StudentRecord that = (StudentRecord) o;
        return grade == that.grade && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, grade);
    }
}