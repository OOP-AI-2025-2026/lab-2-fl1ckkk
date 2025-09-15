package ua.opnu;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас описує студента з іменем, роком навчання та переліком курсів.
 */
public final class Student {

    /**
     * Ім'я студента.
     */
    private String studentName;

    /**
     * Рік навчання.
     */
    private int studyYear;

    /**
     * Курси, на які записаний студент.
     */
    private List<String> courses;

    /**
     * Максимально допустимий рік навчання.
     */
    private static final int MAX_YEAR = 4;

    /**
     * Базова вартість навчання.
     */
    private static final int BASE_TUITION = 20000;

    /**
     * Створює нового студента.
     *
     * @param initName ім'я студента
     * @param initYear рік навчання
     */
    public Student(final String initName, final int initYear) {
        this.studentName = initName;
        if (initYear > MAX_YEAR) {
            this.studyYear = MAX_YEAR;
        } else {
            this.studyYear = initYear;
        }
        this.courses = new ArrayList<>();
    }

    /**
     * Додає курс студенту.
     *
     * @param courseName назва курсу
     */
    public void addCourse(final String courseName) {
        if (courseName != null && !courseName.isEmpty()) {
            courses.add(courseName);
        }
    }

    /**
     * Видаляє всі курси студента.
     */
    public void dropAll() {
        courses.clear();
    }

    /**
     * Повертає кількість курсів.
     *
     * @return кількість курсів
     */
    public int getCourseCount() {
        return courses.size();
    }

    /**
     * Повертає ім'я студента.
     *
     * @return ім'я
     */
    public String getName() {
        return studentName;
    }

    /**
     * Розраховує вартість навчання залежно від року навчання.
     *
     * @return вартість навчання
     */
    public int getTuition() {
        return BASE_TUITION * studyYear;
    }

    /**
     * Повертає рік навчання.
     *
     * @return рік навчання
     */
    public int getYear() {
        return studyYear;
    }
}
