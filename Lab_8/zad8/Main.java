package zad8;

public class Main {
    static void main() {
        try {
            methodA();
        }
        catch (DataProcessingException e) {
            System.out.println("Błąd wykryty");
        }
    }

    static void methodA() {
        methodB();
    }

    static void methodB() {
        methodC();
    }

    static void methodC() {
        throw new DataProcessingException("Błąd w C");
    }
}
