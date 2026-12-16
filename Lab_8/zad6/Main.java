package zad6;

public class Main {
    static void main() {
        try {
            throw new NumberFormatException();
        }
        catch (NumberFormatException e) {
            System.out.println("Number Format Exception");
        }
        catch (RuntimeException e) {
            System.out.println("Runtime Exception");
        }
        catch (Exception e) {
            System.out.println("Exception");
        }
    }
}


/*
Najpierw powinny być catch z najbardziej dokładnymi wyjątkami, a im niżej tym bardziej ogólnie.
Jak ustawimy catch (exception e) to obsłyżymy każdy wyjątek i kążdy inny będzie pominięty
 */