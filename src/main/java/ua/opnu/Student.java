package ua.opnu;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що описує студента: його ім'я, рік навчання та список дисциплін.
 */
public final class Student {

    /** Максимальний рік навчання. */
    private static final int MAX_YEAR = 4;

    /** Вартість навчання за рік у гривнях. */
    private static final int TUITION_PER_YEAR = 20000;

    /** Ім'я студента. */
    private final String studentName;

    /** Рік навчання студента (1-MAX_YEAR). */
    private final int studyYear;

    /** Список дисциплін, які вивчає студент. */
    private final List<String> courses;

    /**
     * Конструктор студента.
     *
     * @param name ім'я студента
     * @param year рік навчання (1-MAX_YEAR)
     */
    public Student(final String name, final int year) {
        if (year < 1 || year > MAX_YEAR) {
            throw new IllegalArgumentException(
                    "Рік навчання повинен бути від 1 до " + MAX_YEAR + "."
            );
        }
        this.studentName = name;
        this.studyYear = year;
        this.courses = new ArrayList<>();
    }

    /**
     * Додає дисципліну до списку студента.
     *
     * @param courseName назва дисципліни
     */
    public void addCourse(final String courseName) {
        this.courses.add(courseName);
    }

    /** Видаляє всі дисципліни студента. */
    public void dropAll() {
        this.courses.clear();
    }

    /**
     * Повертає кількість дисциплін, які вивчає студент.
     *
     * @return кількість дисциплін
     */
    public int getCourseCount() {
        return this.courses.size();
    }

    /**
     * Повертає ім'я студента.
     *
     * @return ім'я
     */
    public String getName() {
        return this.studentName;
    }

    /**
     * Повертає суму грошей, яку студент заплатив за навчання.
     *
     * @return сума у гривнях
     */
    public int getTuition() {
        return this.studyYear * TUITION_PER_YEAR;
    }

    /**
     * Повертає рік навчання студента.
     *
     * @return рік навчання
     */
    public int getYear() {
        return this.studyYear;
    }
}
