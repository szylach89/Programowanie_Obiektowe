package zad3;

public class Main {
    static void main() {
        checkAge(21);
        checkAge(18);
        checkAge(14); // Oczekiwany błąd
    }

    public static void checkAge(int age) throws IllegalArgumentException {
        if (age < 18) {
            throw new IllegalArgumentException("Wiek jest poniżej 18.");
        }

        System.out.println("Wszystko ok");
    }
}
