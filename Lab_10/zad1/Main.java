package zad1;

public class Main {
    static void main() {
        MathOperation dodawanie = (a, b) -> a + b;
        MathOperation odejmowanie = (a, b) -> a - b;
        MathOperation mnozenie = (a, b) -> a * b;
        MathOperation dzielenie = (a, b) -> a / b;

        System.out.println(calculate(2, 3, dodawanie));
        System.out.println(calculate(2, 1, odejmowanie));
        System.out.println(calculate(3, 5, mnozenie));
        System.out.println(calculate(6, 3, dzielenie));
    }

    public static double calculate(double a, double b, MathOperation operation) {
        return operation.calculate(a, b);
    }
}
