package zad5;

public class Main {
    static void main() {
        System.out.println(max(4, 1));
        System.out.println(max("asdf", "qwerty"));
    }

    public static <T extends Comparable<T>> T max(T first, T second) {
        if (first.compareTo(second) >= 0) {
            return first;
        }
        return second;
    }
}
