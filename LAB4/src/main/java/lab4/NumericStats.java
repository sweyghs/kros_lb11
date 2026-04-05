package lab4;

import java.util.List;

public class NumericStats<T extends Number> {
    private final List<T> numbers;

    public NumericStats(List<T> numbers) {
        this.numbers = numbers;
    }

    public double sum() {
        double s = 0.0;
        for (T x : numbers) {
            s += x.doubleValue();
        }
        return s;
    }

    public double average() {
        if (numbers.isEmpty()) {
            return 0.0;
        }
        return sum() / numbers.size();
    }

    public T min() {
        if (numbers.isEmpty()) return null;
        T min = numbers.get(0);
        for (T x : numbers) {
            if (x.doubleValue() < min.doubleValue()) {
                min = x;
            }
        }
        return min;
    }

    public T max() {
        if (numbers.isEmpty()) return null;
        T max = numbers.get(0);
        for (T x : numbers) {
            if (x.doubleValue() > max.doubleValue()) {
                max = x;
            }
        }
        return max;
    }
}