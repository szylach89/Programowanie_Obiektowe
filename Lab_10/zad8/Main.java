package zad8;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    static void main() {
        List<Integer> values =
            List.of(
                1, 2, 3, 4, 5,
                6, 7, 8, 9, 10
            );

        Predicate<Integer> isEven = a -> a % 2 == 0;
        Function<Integer, Integer> mul10 = a -> a*10;

        List<Integer> even10 = values.stream().filter(isEven).map(mul10).toList();

        System.out.println(even10);
    }
}
