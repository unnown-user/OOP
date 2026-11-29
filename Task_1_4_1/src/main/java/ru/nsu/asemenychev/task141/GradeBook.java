package ru.nsu.asemenychev.task141;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import ru.nsu.asemenychev.task141.Grade.ControlType;
import ru.nsu.asemenychev.task141.Grade.GradeValue;

/**
 * Электронная зачетная книжка студента.
 */
public class GradeBook {

    private final List<Semester> semesters = new ArrayList<>();
    private boolean isPaidTuition = true;
    private GradeValue qualificationWorkGrade = null;
    private final int totalExpectedGrades;

    /**
     * Создает зачетную книжку.
     *
     * @param totalExpectedGrades общее количество оценок (экзаменов и дифзачетов) по учебному плану
     */
    public GradeBook(int totalExpectedGrades) {
        if (totalExpectedGrades <= 0) {
            throw new IllegalArgumentException("Общее количество оценок должно быть положительным");
        }
        this.totalExpectedGrades = totalExpectedGrades;
    }

    /**
     * Добавляет информацию о завершенном семестре в зачетную книжку.
     *
     * @param semester добавляемый семестр
     */
    public void addSemester(Semester semester) {
        if (semester == null) {
            throw new IllegalArgumentException("Семестр не может быть null");
        }
        semesters.add(semester);
    }

    public void setPaidTuition(boolean paid) {
        this.isPaidTuition = paid;
    }

    public void setQualificationWorkGrade(GradeValue grade) {
        this.qualificationWorkGrade = grade;
    }

    /**
     * Вычисляет текущий средний балл за все время обучения.
     *
     * @return средний балл (0.0, если оценок нет)
     */
    public double getCurrentAverage() {
        return semesters.stream()
                .flatMap(s -> s.getGrades().stream())
                .mapToInt(g -> g.getValue().getVal())
                .average()
                .orElse(0.0);
    }

    /**
     * Проверяет возможность перевода с платной формы на бюджетную.
     * Условие: отсутствие троек на экзаменах за последние две сессии.
     *
     * @return {@code true}, если перевод возможен
     */
    public boolean canTransferToBudget() {
        if (!isPaidTuition) {
            return false;
        }
        if (semesters.isEmpty()) {
            return true;
        }

        List<Semester> lastTwo = semesters.stream()
                .skip(Math.max(0, semesters.size() - 2))
                .collect(Collectors.toList());

        return lastTwo.stream()
                .flatMap(s -> s.getGrades().stream())
                .noneMatch(g -> g.getType() == ControlType.EXAM
                        && g.getValue() == GradeValue.SATISFACTORY);
    }

    /**
     * Проверяет возможность получения красного диплома (прогноз).
     * Если ВКР еще не сдана, оценивает шансы, предполагая, что все будущие оценки будут "отлично".
     */
    public boolean canGetRedDiploma() {
        if (semesters.isEmpty()) {
            return false;
        }

        if (qualificationWorkGrade != null && qualificationWorkGrade != GradeValue.EXCELLENT) {
            return false;
        }

        List<Grade> allGrades = semesters.stream()
                .flatMap(s -> s.getGrades().stream())
                .filter(g -> g.getType() == ControlType.EXAM
                        || g.getType() == ControlType.DIFF_PASS)
                .collect(Collectors.toList());

        if (allGrades.isEmpty()) {
            return false;
        }

        if (allGrades.stream().anyMatch(g -> g.getValue().getVal() <= 3)) {
            return false;
        }

        int currentCount = allGrades.size();
        if (currentCount > totalExpectedGrades) {
            throw new IllegalStateException("Сдано предметов больше, чем предусмотрено планом!");
        }

        long currentExcellent = allGrades.stream()
                .filter(g -> g.getValue() == GradeValue.EXCELLENT)
                .count();

        long maxPossibleExcellent = currentExcellent + (totalExpectedGrades - currentCount);

        return (double) maxPossibleExcellent / totalExpectedGrades >= 0.75;
    }

    /**
     * Проверяет возможность получения повышенной стипендии в текущем семестре.
     * Условие: отсутствие троек в текущем семестре и средний балл не ниже 4.5.
     *
     * @return {@code true}, если стипендия положена
     */
    public boolean canGetIncreasedScholarship() {
        if (semesters.isEmpty()) {
            return false;
        }

        Semester currentSemester = semesters.get(semesters.size() - 1);
        List<Grade> currentGrades = currentSemester.getGrades();

        if (currentGrades.isEmpty()) {
            return false;
        }

        if (currentGrades.stream().anyMatch(g -> g.getValue().getVal() <= 3)) {
            return false;
        }

        double average = currentGrades.stream()
                .mapToInt(g -> g.getValue().getVal())
                .average()
                .orElse(0.0);

        return average >= 4.5;
    }
}