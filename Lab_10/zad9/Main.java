package zad9;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    static void main() {
        List<String> imiona = List.of(
                "Anna", "Jan", "Aleksandra", "Piotr", "Alicja"
        );

        Predicate<String> min5 = text -> text.length() >= 5;
        Predicate<String> aNaStart =text -> text.matches("A.*");
        Predicate<String> cond = min5.and(aNaStart);

        Function<String, String> naDuze = String::toUpperCase;

        List<String> imionaNaA = imiona.stream().filter(cond).map(naDuze).toList();

        imionaNaA.forEach(System.out::println);
    }
}
