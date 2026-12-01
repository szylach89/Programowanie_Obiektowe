package zad11;


public class Main {

    public static void main(String[] args) {
        A object = new B();

        object.show();
    }
}

/*
1. Konstruktor A (jak się dziedziczy to kompilator wsadza super() w konstrukto, chyba że został jawnie wywołany,
tu na start wywołuje super())
2. Konstruktor B

Show wyświetla implementacje z B ponieważ zostało użyte nadpisanie
 */