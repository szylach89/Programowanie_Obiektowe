package zad2;

public class Main {
    static void main() {
        System.out.println(divide(4, 2));
        System.out.println(divide(4, 0));
    }

    public static int divide(int a, int b) {
        try {
            return a / b;
        }
        catch (ArithmeticException e) {
            System.out.println("Nie można wykonać operacji");
            return 0;
        }
    }

    /*
    Teoretycznie może lepiej by było sprawdzić czy b == 0,
    W ten sposób zapobiegamy wyrzuceniu ArythmeticException z tego powodu
     */
}
