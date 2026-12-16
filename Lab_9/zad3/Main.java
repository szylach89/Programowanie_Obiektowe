package zad3;

import java.util.List;

public class Main {
    static void main() {
        List<Integer> l1 = List.of(3, 5, 2, 9);
        List<String> l2 = List.of("a", "c", "b", "d");
        List<String> l3 = List.of();

        System.out.println(first(l1));
        System.out.println(first(l2));
        // System.out.println(first(l3)); Błąd wyrzuca tak jak można było się spodziewać
    }

    public static <T> T first(List<T> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Pusta lista");
        }
        return values.get(0);
    }
}
