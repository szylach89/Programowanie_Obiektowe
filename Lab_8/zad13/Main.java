package zad13;

import java.io.IOException;

public class Main {
    static void main() {
        try {
            loadConfiguration();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getCause());
        }
    }

    public static void loadConfiguration(){
        try {
            throw new IOException("");
        }
        catch (IOException e) {
            throw new ConfigurationException("Błąd w konfiguracji", e);
        }
    }
}
