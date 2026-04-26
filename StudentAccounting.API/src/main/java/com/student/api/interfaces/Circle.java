package com.student.api.interfaces;

/**
 * Класс "Круг", который умеет рисовать себя (реализует IDrawable)
 */
public class Circle implements IDrawable {

    // Поля круга
    private double radius;  // радиус (double - дробное число)
    private int x;          // координата центра X
    private int y;          // координата центра Y

    /**
     * Конструктор круга
     * @param radius радиус
     * @param x координата центра X
     * @param y координата центра Y
     */
    public Circle(double radius, int x, int y) {
        this.radius = radius;
        this.x = x;
        this.y = y;
    }

    /**
     * Реализация метода draw() - рисуем круг
     * %d - целое число, %f - дробное, %n - перевод строки
     */
    @Override
    public void draw() {
        System.out.printf("Рисуем круг радиусом %.2f в центре (%d, %d)%n", radius, x, y);
    }
}