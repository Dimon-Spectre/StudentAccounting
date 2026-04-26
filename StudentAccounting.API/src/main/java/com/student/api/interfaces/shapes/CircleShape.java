package com.student.api.interfaces.shapes;

/**
 * Класс круга с вычислением площади и периметра
 */
public class CircleShape implements IShape {
    private double radius;

    public CircleShape(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("Круг (радиус = %.2f)", radius);
    }
}