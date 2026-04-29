package com.student.bll.services;

import java.util.List;

public class GradeCalculator {

    public double calculateAverageGrade(List<Integer> grades) {
        if (grades == null) {
            throw new IllegalArgumentException("Список оценок не может быть null");
        }
        if (grades.isEmpty()) {
            throw new IllegalStateException("Список оценок не может быть пустым");
        }
        double sum = 0;
        for (int grade : grades) {
            if (grade < 2 || grade > 5) {
                throw new IllegalArgumentException("Оценка " + grade + " должна быть в диапазоне от 2 до 5");
            }
            sum += grade;
        }
        return sum / grades.size();
    }

    public String getLetterGrade(double grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка " + grade + " должна быть в диапазоне от 2 до 5");
        }
        if (grade >= 4.5) return "A";
        if (grade >= 3.5) return "B";
        if (grade >= 2.5) return "C";
        return "F";
    }

    public boolean isPassing(double grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка " + grade + " должна быть в диапазоне от 2 до 5");
        }
        return grade >= 3;
    }

    public GradeDistribution getGradeDistribution(List<Integer> grades) {
        if (grades == null) {
            throw new IllegalArgumentException("Список оценок не может быть null");
        }
        if (grades.isEmpty()) {
            throw new IllegalStateException("Список оценок не может быть пустым");
        }

        GradeDistribution distribution = new GradeDistribution();

        for (int grade : grades) {
            if (grade < 2 || grade > 5) {
                throw new IllegalArgumentException("Оценка " + grade + " должна быть в диапазоне от 2 до 5");
            }
            distribution.addGrade(grade);
        }

        return distribution;
    }
}

