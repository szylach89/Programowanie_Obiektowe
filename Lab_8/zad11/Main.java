package zad11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;

public class Main {
    static void main() {
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e) {
            System.out.println("Wyjątek IOException złapany:");
            System.out.println(e.getMessage());
        }
        /*
        Szczerze nie wiem jak mam podać plik aby program go wykrył, cokolwiek nie spróbuje to niby plik nie istnieje
         */
    }
}
