package zad2;

import java.util.function.Predicate;

public class Main {
    static void main() {
        Predicate<String> niePusty = text -> !text.isEmpty();
        Predicate<String> min5znak = text -> text.length() >= 5;
        Predicate<String> cyfry = text -> text.matches(".*[0-9].*");
        Predicate<String> wystarczjacodlugi = niePusty.and(min5znak);
        Predicate<String> poprawny = wystarczjacodlugi.and(cyfry);

        System.out.println(poprawny.test("Haslo123"));
        System.out.println(poprawny.test("H123"));
        System.out.println(poprawny.test("Haslo"));
        System.out.println(poprawny.test("p4ssw"));
    }
}
