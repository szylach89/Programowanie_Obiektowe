package zad1;

public class Main {
    static void main() {
        Box<Integer> b1 = new Box<>(20);
        Box<String> b2 = new Box<>("tekst");
        Box<Double> b3 = new Box<>(20.5);

        // Box<Integer> b4 = new Box<>("asdf"); Wyrzuca błąd w runtime, po kompilacji
    }
}
