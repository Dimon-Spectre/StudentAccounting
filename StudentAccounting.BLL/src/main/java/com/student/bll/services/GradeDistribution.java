package com.student.bll.services;

/**
 * Класс для хранения распределения оценок (DTO)
 * <p>
 * Объяснение полей:
 * - excellentCount: количество пятёрок (5)
 * - goodCount: количество четвёрок (4)
 * - satisfactoryCount: количество троек (3)
 * - unsatisfactoryCount: количество двоек (2)
 * - totalCount: общее количество оценок
 * <p>
 * Процентные поля вычисляются автоматически по формуле:
 * percentage = (count / totalCount) * 100
 */
public class GradeDistribution {
    private int excellentCount = 0;      // 5
    private int goodCount = 0;            // 4
    private int satisfactoryCount = 0;    // 3
    private int unsatisfactoryCount = 0;  // 2
    private int totalCount = 0;           // Всего оценок

    public void addGrade(int grade) {
        totalCount++;
        switch (grade) {
            case 5:
                excellentCount++;
                break;
            case 4:
                goodCount++;
                break;
            case 3:
                satisfactoryCount++;
                break;
            case 2:
                unsatisfactoryCount++;
                break;
        }
    }

    // Геттеры
    public int getExcellentCount() {
        return excellentCount;
    }

    public int getGoodCount() {
        return goodCount;
    }

    public int getSatisfactoryCount() {
        return satisfactoryCount;
    }

    public int getUnsatisfactoryCount() {
        return unsatisfactoryCount;
    }

    public int getTotalCount() {
        return totalCount;
    }

    // Процентные значения (вычисляются "на лету")
    public double getExcellentPercentage() {
        return totalCount > 0 ? (double) excellentCount / totalCount * 100 : 0;
    }

    public double getGoodPercentage() {
        return totalCount > 0 ? (double) goodCount / totalCount * 100 : 0;
    }

    public double getSatisfactoryPercentage() {
        return totalCount > 0 ? (double) satisfactoryCount / totalCount * 100 : 0;
    }

    public double getUnsatisfactoryPercentage() {
        return totalCount > 0 ? (double) unsatisfactoryCount / totalCount * 100 : 0;
    }
}
