package ua.opnu;

/**
 * Клас описує часовий проміжок у годинах і хвилинах.
 */
public final class TimeSpan {

    /**
     * Кількість годин.
     */
    private int hours;

    /**
     * Кількість хвилин.
     */
    private int minutes;

    /**
     * Кількість хвилин у годині.
     */
    private static final int MINUTES_IN_HOUR = 60;

    /**
     * Максимально допустима кількість хвилин (0–59).
     */
    private static final int MAX_MINUTES = 59;

    /**
     * Створює новий об'єкт часової тривалості.
     *
     * @param initHours   початкові години
     * @param initMinutes початкові хвилини
     */
    public TimeSpan(final int initHours, final int initMinutes) {
        this.hours = initHours;
        this.minutes = initMinutes;
        normalize();
    }

    /**
     * Повертає кількість годин.
     *
     * @return години
     */
    public int getHours() {
        return hours;
    }

    /**
     * Повертає кількість хвилин.
     *
     * @return хвилини
     */
    public int getMinutes() {
        return minutes;
    }

    /**
     * Додає години та хвилини до поточного об’єкта.
     *
     * @param addHours   години
     * @param addMinutes хвилини
     */
    public void add(final int addHours, final int addMinutes) {
        this.hours += addHours;
        this.minutes += addMinutes;
        normalize();
    }

    /**
     * Додає інший часовий проміжок.
     *
     * @param timespan інший об’єкт TimeSpan
     */
    public void addTimeSpan(final TimeSpan timespan) {
        if (timespan != null) {
            this.hours += timespan.hours;
            this.minutes += timespan.minutes;
            normalize();
        }
    }

    /**
     * Повертає загальну кількість годин.
     *
     * @return години (з десятковою частиною)
     */
    public double getTotalHours() {
        return hours + (minutes / (double) MINUTES_IN_HOUR);
    }

    /**
     * Повертає загальну кількість хвилин.
     *
     * @return хвилини
     */
    public int getTotalMinutes() {
        return hours * MINUTES_IN_HOUR + minutes;
    }

    /**
     * Віднімає інший часовий проміжок.
     *
     * @param span об’єкт TimeSpan
     */
    public void subtract(final TimeSpan span) {
        if (span != null) {
            this.hours -= span.hours;
            this.minutes -= span.minutes;
            normalize();
        }
    }

    /**
     * Масштабує часовий проміжок.
     *
     * @param factor множник
     */
    public void scale(final int factor) {
        this.hours *= factor;
        this.minutes *= factor;
        normalize();
    }

    /**
     * Перетворює часовий проміжок у рядок.
     *
     * @return рядок у форматі "H hours, M minutes"
     */
    @Override
    public String toString() {
        return hours + " hours, " + minutes + " minutes";
    }

    /**
     * Нормалізує значення годин і хвилин.
     */
    private void normalize() {
        if (minutes > MAX_MINUTES || minutes < 0) {
            int extraHours = minutes / MINUTES_IN_HOUR;
            int remainderMinutes = minutes % MINUTES_IN_HOUR;

            if (remainderMinutes < 0) {
                extraHours -= 1;
                remainderMinutes += MINUTES_IN_HOUR;
            }

            hours += extraHours;
            minutes = remainderMinutes;
        }
    }
}
