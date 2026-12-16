package zad4;

public class Main {
    static void main() {
        NumberBox<Integer> nb1 = new NumberBox<>(3);
        NumberBox<Double> nb2 = new NumberBox<>(12.5);
        NumberBox<Long> nb3 = new NumberBox<>(20L);

        System.out.println(nb1.doubleValue());
        System.out.println(nb2.doubleValue());
        System.out.println(nb3.doubleValue());

        System.out.println(nb1.square());
        System.out.println(nb2.square());
        System.out.println(nb3.square());

        // NumberBox<String> nb4 = new NumberBox<>("abcd"); type argument java.lang.String is not within bounds of type-variable
    }
}
