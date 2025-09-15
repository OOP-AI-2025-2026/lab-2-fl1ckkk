package ua.opnu;

/**
 * Точка входу для швидкого тестування класів TimeSpan, BankAccount та Student.
 */
public final class Main {

    /**
     * Приватний конструктор, щоб заборонити створення об'єктів цього
     * утилітарного класу.
     */
    private Main() {
        throw new AssertionError("No instances of Main");
    }

    /**
     * Точка входу програми.
     *
     * @param args аргументи командного рядка
     */
    public static void main(final String[] args) {

        // Константи для TimeSpan
        final int time1Hours = 2;
        final int time1Minutes = 30;
        final int time2Hours = 1;
        final int time2Minutes = 45;

        // Константи для BankAccount
        final int ivanBalance = 1000;
        final int olenaBalance = 500;
        final int transactionFee = 10;
        final int withdrawAmount = 200;
        final int transferAmount = 300;

        // Константи для Student
        final int year = 2;
        final String course1 = "Математика";
        final String course2 = "Програмування";
        final String course3 = "Фізика";
        final int tuitionPerYear = 20000;

        // TimeSpan demo
        TimeSpan t1 = new TimeSpan(time1Hours, time1Minutes);
        TimeSpan t2 = new TimeSpan(time2Hours, time2Minutes);
        t1.addTimeSpan(t2);
        System.out.println("t1 після додавання: " + t1);
        t1.scale(2);
        System.out.println("t1 після масштабування x2: " + t1);
        System.out.println("t1 всього хвилин: " + t1.getTotalMinutes());
        System.out.println("t1 всього годин: " + t1.getTotalHours());

        // BankAccount demo
        BankAccount acc1 = new BankAccount("Іван", ivanBalance);
        BankAccount acc2 = new BankAccount("Олена", olenaBalance);
        acc1.setTransactionFee(transactionFee);

        System.out.println("Баланс Івана: " + acc1.getBalance());
        System.out.println("Баланс Олени: " + acc2.getBalance());

        acc1.withdraw(withdrawAmount);
        System.out.println("Баланс Івана після зняття: " + acc1.getBalance());

        acc1.transfer(acc2, transferAmount);
        System.out.println("Баланс Івана після переказу: " + acc1.getBalance());
        System.out.println("Баланс Олени після переказу: " + acc2.getBalance());

        // Student demo
        Student student = new Student("Андрій", year);
        student.addCourse(course1);
        student.addCourse(course2);
        student.addCourse(course3);

        String name = student.getName();
        System.out.println(name + ": кількість вивчаємих дисциплін - "
                + student.getCourseCount());
        System.out.println(name + ": рік навчання - " + student.getYear());
        System.out.println(name + ": заплатив за навчання - "
                + (student.getYear() * tuitionPerYear));
    }
}

