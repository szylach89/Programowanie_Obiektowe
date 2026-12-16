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

/*
Użyto 2 różnych typów wyjątków żeby dobrze je skategoryzować
jeżeli wartość < 0 to to jest nieprawidłowa wartość,
a gdy wartość > saldo to tej operacji nie możnna wykonać, nie ma wystarzczająców środków na koncie,
jest to jednak inne niż IllegalArgument ponieważ argument był prawidłowy(wartość > 0)
 */
