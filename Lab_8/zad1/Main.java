package zad1;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        int liczba;

        try {
            liczba = Integer.parseInt(input);
        }
        catch (NumberFormatException e) {
            liczba = 0;
            System.out.println("Nie można zmienić podanego tekstu na liczbe.");
        }

        System.out.println(liczba);
    }
}
