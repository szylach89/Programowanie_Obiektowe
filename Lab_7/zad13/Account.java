package zad13;

public class Account {

    private double balance; // zmiana na private
    private String owner; // owner nie powinien być static

    public Account(
            String owner,
            double balance
    ) {
        this.owner = owner;
        this.balance = balance;
        // brak this.
    }

    public void deposit( // usunięcie static, dodanie sprawdzania
            double amount
    ) {
        if (amount > 0) {
            balance += amount;
        }
    }
}
