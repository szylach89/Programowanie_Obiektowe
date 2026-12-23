package zad6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    static void main() {
        Comparator<String> comparator =
            new Comparator<String>() {

                @Override
                public int compare(
                    String first,
                    String second
                ) {
                    return Integer.compare(
                        first.length(),
                        second.length()
                    );
                }
            };

        Comparator<String> compLambda = Comparator.comparingInt(String::length);

        List<String> texts = new ArrayList<>();
        texts.add("a");
        texts.add("aaaa");
        texts.add("aa");
        texts.add("AAAAAAAAAAAAA");

        texts.sort(compLambda);

        texts.forEach(System.out::println);
    }
}
