package com.student.api.interfaces.shapes;

/**
 * Класс куба
 */
public class Cube implements I3DShape {
    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return 6 * side * side;
    }

    @Override
    public double getPerimeter() {
        return 12 * side;
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }

    @Override
    public String toString() {
        return String.format("Куб (ребро = %.2f)", side);
    }
}