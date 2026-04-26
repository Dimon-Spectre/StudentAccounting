package com.student.api.interfaces.shapes;

/**
 * Утилита для вывода информации о фигуре
 */
public class ShapeHelper {
    public static void printShapeInfo(IShape shape) {
        System.out.println("\n--- Информация о фигуре ---");
        System.out.println("Фигура: " + shape);
        System.out.printf("Площадь: %.2f%n", shape.getArea());
        System.out.printf("Периметр: %.2f%n", shape.getPerimeter());
    }
}