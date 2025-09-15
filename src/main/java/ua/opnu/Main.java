package ua.opnu;

/**
 * Точка входу для швидкого тестування класів TimeSpan, BankAccount та Student.
 */
public final class Main {

    /** Приватний конструктор, щоб заборонити створення об'єктів. */
    private Main() {
        throw new AssertionError("No instances of Main");
    }

    /** Години для першого TimeSpan. */
    private static final int T1_HOURS = 2;

    /** Хвилини для першого TimeSpan. */
    private static final int T1_MINUTES = 30;

    /** Години для другого TimeSpan. */
    private static final int T2_HOURS = 1;

    /** Хвилини для другого TimeSpan. */
    private static final int T2_MINUTES = 45;

    /** Початковий баланс для першого рахунку. */
    private static final int ACC1_INITIAL_BALANCE = 1000;

    /** Початковий баланс для другого рахунку. */
    private static final int ACC2_INITIAL_BALANCE = 500;

    /** Комісія за транзакцію. */
    private static final int TRANSACTION_FEE = 10;

    /** Сума для зняття грошей. */
    private static final int WITHDRAW_AMOUNT = 200;

    /** Сума для переказу грошей. */
    private static final int TRANSFER_AMOUNT = 300;

    /**
     * Точка входу програми.
     *
     * @param args аргументи командного рядка.
     */
    public static void main(final String[] args) {

        // TimeSpan demo
        TimeSpan t1 = new TimeSpan(T1_HOURS, T1_MINUTES);
        TimeSpan t2 = new TimeSpan(T2_HOURS, T2_MINUTES);
        t1.addTimeSpan(t2);
        System.out.println("t1 після додавання: " + t1);
        t1.scale(2);
        System.out.println("t1 після масштабування x2: " + t1);
        System.out.println("t1 всього хвилин: " + t1.getTotalMinutes());
        System.out.println("t1 всього годин: " + t1.getTotalHours());

        // BankAccount demo
        BankAccount acc1 = new BankAccount("Іван", ACC1_INITIAL_BALANCE);
        BankAccount acc2 = new BankAccount("Олена", ACC2_INITIAL_BALANCE);
        acc1.setTransactionFee(TRANSACTION_FEE);

        System.out.println("Баланс Івана: " + acc1.getBalance());
        System.out.println("Баланс Олени: " + acc2.getBalance());

        acc1.withdraw(WITHDRAW_AMOUNT);
        System.out.println("Баланс Івана після зняття: " + acc1.getBalance());

        acc1.transfer(acc2, TRANSFER_AMOUNT);
        System.out.println(
                "Баланс Івана після переказу: " + acc1.getBalance());
        System.out.println(
                "Баланс Олени після переказу: " + acc2.getBalance());

        // Student demo
        Student student = new Student("Андрій", 2);
        student.addCourse("Математика");
        student.addCourse("Програмування");
        student.addCourse("Фізика");

        String name = student.getName();
        System.out.println(name + ": кількість вивчаємих дисциплін - "
                + student.getCourseCount());
        System.out.println(name + ": рік навчання - " + student.getYear());
        System.out.println(
                name + ": заплатив за навчання - " + student.getTuition());
    }
}
