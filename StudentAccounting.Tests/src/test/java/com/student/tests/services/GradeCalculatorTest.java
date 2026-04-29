package com.student.tests.services;

import com.student.bll.services.GradeCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    // ... остальные тесты (calculateAverageGrade, getLetterGrade, isPassing) ...

    @Test
    @DisplayName("Расчёт распределения оценок")
    void getGradeDistribution_ValidGrades_ReturnsCorrectDistribution() {
        List<Integer> grades = List.of(5, 5, 4, 4, 4, 3, 2);
        var distribution = calculator.getGradeDistribution(grades);

        assertEquals(2, distribution.getExcellentCount());
        assertEquals(3, distribution.getGoodCount());
        assertEquals(1, distribution.getSatisfactoryCount());
        assertEquals(1, distribution.getUnsatisfactoryCount());
        assertEquals(7, distribution.getTotalCount());
    }

    @Test
    @DisplayName("Проценты распределения вычисляются корректно")
    void getGradeDistribution_PercentagesCalculatedCorrectly() {
        List<Integer> grades = List.of(5, 5, 4, 3);
        var distribution = calculator.getGradeDistribution(grades);

        assertEquals(50.0, distribution.getExcellentPercentage(), 0.01);
        assertEquals(25.0, distribution.getGoodPercentage(), 0.01);
        assertEquals(25.0, distribution.getSatisfactoryPercentage(), 0.01);
        assertEquals(0.0, distribution.getUnsatisfactoryPercentage(), 0.01);
    }
}