package zad6;

import java.util.List;

public class Main {
    static void main() {
        List<Integer> l1 = List.of(4, 2 ,3, 1);
        List<Double> l2 = List.of(2.4, 1.2 ,3.2, 9.2);
        System.out.println(sum(l1));
        System.out.println(sum(l2));
    }

    public static double sum(List<? extends Number> values) {
        double result = 0;

        // values.add(3); Błąd, nie wiemy jaki konkretnie typ jest czy to List<Integer> czy List<Double>

        for (Number value : values) {
            result += value.doubleValue();
        }

        return result;
    }
}
