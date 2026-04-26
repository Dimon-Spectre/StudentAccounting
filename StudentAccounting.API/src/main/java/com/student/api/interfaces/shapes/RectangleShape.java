package com.student.api.interfaces.shapes;

/**
 * Класс прямоугольника
 */
public class RectangleShape implements IShape {
    private double width;
    private double height;

    public RectangleShape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return String.format("Прямоугольник (%.2f x %.2f)", width, height);
    }
}