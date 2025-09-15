package ua.opnu;

/**
 * Клас для опису банківського рахунку клієнта.
 */
public final class BankAccount {

    /** Ім'я власника рахунку. */
    private final String accountName;

    /** Поточний баланс рахунку. */
    private double balance;

    /** Сума комісії за транзакцію. */
    private double transactionFee;

    /**
     * Конструктор банківського рахунку.
     *
     * @param name ім'я власника
     * @param initialBalance початковий баланс
     */
    public BankAccount(final String name, final double initialBalance) {
        this.accountName = name;
        this.balance = initialBalance;
        this.transactionFee = 0;
    }

    /**
     * Встановлює суму комісії за транзакцію.
     *
     * @param fee сума комісії
     */
    public void setTransactionFee(final double fee) {
        if (fee >= 0) {
            this.transactionFee = fee;
        }
    }

    /**
     * Поповнення рахунку.
     *
     * @param amount сума для внесення
     */
    public void deposit(final double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    /**
     * Повертає поточний баланс.
     *
     * @return баланс
     */
    public double getBalance() {
        return this.balance;
    }

    /**
     * Зняття коштів з рахунку з урахуванням комісії.
     *
     * @param amount сума для зняття
     * @return true, якщо успішно знято
     */
    public boolean withdraw(final double amount) {
        if (amount > 0 && this.balance >= amount + this.transactionFee) {
            this.balance -= (amount + this.transactionFee);
            return true;
        }
        return false;
    }

    /**
     * Переказ коштів на інший рахунок.
     *
     * @param receiver рахунок одержувача
     * @param amount сума переказу
     * @return true, якщо успішно
     */
    public boolean transfer(final BankAccount receiver, final double amount) {
        if (amount > 0 && this.balance >= amount + this.transactionFee) {
            this.balance -= (amount + this.transactionFee);
            receiver.deposit(amount);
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
        return this.accountName;
    }
}
