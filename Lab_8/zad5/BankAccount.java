package zad5;

public class BankAccount {
    private double saldo;

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Nieprawidłowa wartośc (<= 0)");
        }

        if (saldo < amount) {
            throw new InsufficientFundsException("Za mało środków");
        }

        saldo -= amount;
    }
}
