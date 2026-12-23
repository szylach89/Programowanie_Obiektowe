package zad4;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class Main {
    static void main() {
        Supplier<String> gen = () -> "Nowe zadanie";
        Consumer<String> log = text -> System.out.println("[LOG] " + text);

        log.accept(gen.get());
    }
}
