package zad10;

class TextValidator extends Validator {
    @Override
    public boolean isValid(
            String text
    ) {
        return text != null
                && !text.isBlank();
    }
}

public class Main {
    static void main() {
        Validator first = new TextValidator();

        Validator second = new TextValidator();

        System.out.println(first.isValid("First"));
        System.out.println(second.isValid(""));
    }
}

/*
Klasa anonimowa nie jest najlepszym rozwiązaniem,
Powinno rozważyć użycie nazwanego typu ponieważ klasa anonimowa jest używana wielokrotnie
 */