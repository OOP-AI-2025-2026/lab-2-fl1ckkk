package ua.opnu;

/**
 * Клас, що представляє банківський рахунок.
 */
public class BankAccount {

    /** Ім'я власника рахунку. */
    String accountName;

    /** Баланс рахунку. */
    double balance;

    /** Комісія за транзакції. */
    double transactionFee;

    /**
     * Створює новий рахунок з вказаним ім'ям та початковим балансом.
     *
     * @param name ім'я власника рахунку
     * @param initialBalance початковий баланс
     */
    public BankAccount(final String name, final double initialBalance) {
        this.accountName = name;
        this.balance = initialBalance;
        this.transactionFee = 0;
    }

    /**
     * Повертає баланс рахунку.
     *
     * @return баланс
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Встановлює комісію за транзакції.
     *
     * @param fee розмір комісії
     */
    public void setTransactionFee(final double fee) {
        this.transactionFee = fee;
    }

    /**
     * Знімає гроші з рахунку.
     *
     * @param amount сума зняття
     */
    public void withdraw(final double amount) {
        balance -= (amount + transactionFee);
    }

    /**
     * Переказує гроші на інший рахунок.
     *
     * @param target рахунок отримувача
     * @param amount сума переказу
     */
    public void transfer(final BankAccount target, final double amount) {
        this.withdraw(amount);
        target.balance += amount;
    }

    /**
     * Повертає ім'я власника рахунку.
     *
     * @return ім'я
     */
    public String getName() {
        return accountName;
    }
}
