package zad10;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;

public class Main {
    static void main() {
        try {
            printFile("data.txt");
        }
        catch (IOException e) {
            System.out.println("Wyjątek IOException złapany:");
            System.out.println(e.getMessage());
        }
        /*
        Szczerze nie wiem jak mam podać plik aby program go wykrył, cokolwiek nie spróbuje to niby plik nie istnieje
         */
    }

    static void printFile(String path) throws IOException {
        if (path == null) {
            throw new IOException("Pusta śćieżka");
        }
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(Paths.get(path));
        }
    }
}
