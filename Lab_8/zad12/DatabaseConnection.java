package zad12;

import java.lang.AutoCloseable;

public class DatabaseConnection implements AutoCloseable {
    public DatabaseConnection() {
        System.out.println("Połączenie otwarte.");
    }

    public void querry() {
        System.out.println("Wykonuje zapytanie.");
    }

    @Override
    public void close() throws Exception {
        System.out.println("Połączenie zamknięte");
    }
}
