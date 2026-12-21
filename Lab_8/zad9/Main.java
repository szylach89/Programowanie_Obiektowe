package zad9;

public class Main {
    static void main() {
        try {
            System.out.println("Try");
            throw new RuntimeException("Exception");
        }
        catch (RuntimeException e) {
            System.out.println("Blok Exception");

            throw e;
        }
        finally {
            System.out.println("Blok finally");
        }
    }
}

/*
Brak wyjątku
- try
- finally

Wyjątek obsłużony
- try
- catch
- finally

Ponownie rzucony wyjątek
- try
- catch
- finally
- Błąd
 */
