package zad7;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    static void main() {
        Consumer<String> uno = System.out::println; // Referencja do konkretnego obiektu
        Function<String, Integer> dos = String::length; // Referencja do metody instancujnej typu
        Function<String, Integer> tres = Integer::parseInt; // Referencja do metody statycznej
        Supplier<List<String>> quattro = ArrayList::new; // Referencja do konstruktora
        BiPredicate<String, String> finco = String::equals; // Referencja z 2 argumentami
    }
}
