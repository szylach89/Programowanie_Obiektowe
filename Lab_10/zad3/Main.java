package zad3;

import java.util.function.Function;

public class Main {
    static void main() {
        Function<String, String> trim = String::trim;
        Function<String, Integer> length = String::length;
        Function<String, Integer> trimLength = trim.andThen(length);

        System.out.println(trimLength.apply("   Java   "));
        System.out.println(trimLength.apply("Napis   "));
        System.out.println(trimLength.apply("   Coś dłuższego         "));
    }
}
