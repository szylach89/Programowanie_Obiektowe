package zad14;

public class Main {
    static void main() {
        int a = readNumber("abd");
    }

    public static int readNumber(
            String text
    ){
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Nie można było sformatować podanego tekstu na liczbę! Ustawiono domyślnie 0");
            return 0;
        }
    }
}

/*
throws Exception jest nie potrzebne
ogólnie to Exception jest złym pomysłem, powinno się bardziej sprecyzować jaki wyjątek np. NumberFormatException
teoretycznie zwykłe zwracanie 0 przy wyjątku traci informacje że to 0 jest przez wyjątek a nie np przez podaną wart. 0
DO odróżnienia można np. dodać system.out.println informujący o zastałej sytuacji
 */
