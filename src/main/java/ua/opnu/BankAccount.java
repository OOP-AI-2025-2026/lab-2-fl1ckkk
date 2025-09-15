package ua.opnu;

/**
 * Клас описує банківський рахунок клієнта з балансом і комісією за транзакції.
 */
public final class BankAccount {

    /**
     * Ім'я власника рахунку.
     */
    private String accountName;

    /**
     * Баланс рахунку.
     */
    private double accountBalance;

    /**
     * Комісія за транзакції.
     */
    private double transactionFee;

    /**
     * Конструктор створює банківський рахунок з ім'ям і початковим балансом.
     *
     * @param name    ім'я власника рахунку
     * @param balance початковий баланс
     */
    public BankAccount(final String name, final double balance) {
        this.accountName = name;
        this.accountBalance = balance;
        this.transactionFee = 0;
    }

    /**
     * Встановлює комісію за транзакції.
     *
     * @param fee розмір комісії (не менше 0)
     */
    public void setTransactionFee(final double fee) {
        if (fee >= 0) {
            this.transactionFee = fee;
        }
    }

    /**
     * Додає гроші на рахунок.
     *
     * @param amount сума для внесення (> 0)
     */
    public void deposit(final double amount) {
        if (amount > 0) {
            accountBalance += amount;
        }
    }

    /**
     * Повертає поточний баланс рахунку.
     *
     * @return баланс рахунку
     */
    public double getBalance() {
        return this.accountBalance;
    }

    /**
     * Знімає гроші з рахунку з урахуванням комісії.
     *
     * @param amount сума для зняття (> 0)
     * @return true, якщо зняття вдалося; false, якщо баланс недостатній
     */
    public boolean withdraw(final double amount) {
        if (amount > 0 && accountBalance >= amount + transactionFee) {
            accountBalance -= (amount + transactionFee);
            return true;
        }
        return false;
    }

    /**
     * Виконує переказ коштів між рахунками.
     *
     * @param receiver рахунок одержувача
     * @param amount   сума переказу (> 0)
     * @return true, якщо переказ виконано успішно, інакше false
     */
    public boolean transfer(final BankAccount receiver, final double amount) {
        if (receiver == null || amount <= 0) {
            return false;
        }
        if (accountBalance >= amount + transactionFee) {
            this.accountBalance -= (amount + transactionFee);
            receiver.accountBalance += amount;
            return true;
        }
        return false;
    }

    /**
     * Повертає ім'я власника рахунку.
     *
     * @return ім'я власника
     */
    public String getName() {
        return accountName;
    }
}
