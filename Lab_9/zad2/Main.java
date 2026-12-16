package zad2;

public class Main {
    static void main() {
        Pair<String, Integer> p1 = new Pair<>("Klucz", 89);
        Pair<Integer, String> p2 = new Pair<>(1, "Wartość");

        System.out.println(p1.getKey() + ": " + p1.getValue());
        System.out.println(p2.getKey() + ": " + p2.getValue());
    }
}
