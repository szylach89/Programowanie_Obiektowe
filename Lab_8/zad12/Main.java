package zad12;

public class Main {
    static void main() {
        try (DatabaseConnection dbc = new DatabaseConnection()) {
            dbc.querry();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
